package com.nomoreproblem.postpound

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.FragmentSearchUserBinding
import org.json.JSONObject
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SearchUserFragment : Fragment() {

    private lateinit var binding: FragmentSearchUserBinding
    private lateinit var userSearchAdapter: UserSearchAdapter
    private lateinit var requestQueue: RequestQueue

    private val searchedUsers = ArrayList<ClassUserSearch>()
    private var currentUserId: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        currentUserId = arguments?.getInt(ARG_USER_ID, 1) ?: 1
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        requestQueue = Volley.newRequestQueue(requireContext())

        setupRecyclerView()
        setupSearchControls()
        focusSearchInput()
    }

    private fun setupRecyclerView() {
        userSearchAdapter = UserSearchAdapter(searchedUsers) { selectedUser ->
            hideKeyboard()
            val intent = Intent(requireContext(), ChatDetailActivity::class.java).apply {
                putExtra("CURRENT_USER_ID", currentUserId)
                putExtra("OTHER_USER_ID", selectedUser.userId)
                putExtra("OTHER_USER_NAME", selectedUser.username)
                putExtra("OTHER_USER_AVATAR", selectedUser.avatar)
            }
            startActivity(intent)
        }

        binding.searchUsers.apply {
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
            adapter = userSearchAdapter
        }
    }

    private fun setupSearchControls() {
        binding.btnBack.setOnClickListener {
            hideKeyboard()
            parentFragmentManager.popBackStack()
        }

        binding.btnClearSearch.setOnClickListener {
            binding.addSearchUser.text.clear()
            searchedUsers.clear()
            userSearchAdapter.notifyDataSetChanged()
        }

        binding.addSearchUser.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                binding.btnClearSearch.visibility =
                    if (s.isNullOrBlank()) View.GONE else View.VISIBLE
            }
        })

        binding.btnSearch.setOnClickListener {
            launchSearch()
        }

        binding.addSearchUser.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                launchSearch()
                true
            } else {
                false
            }
        }
    }

    private fun launchSearch() {
        val query = binding.addSearchUser.text.toString().trim()
        if (query.isEmpty()) {
            Toast.makeText(requireContext(), "Enter a username to search", Toast.LENGTH_SHORT).show()
            return
        }
        hideKeyboard()
        searchUsers(query)
    }

    private fun focusSearchInput() {
        binding.addSearchUser.requestFocus()
        val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(binding.addSearchUser, InputMethodManager.SHOW_IMPLICIT)
    }

    private fun hideKeyboard() {
        val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.addSearchUser.windowToken, 0)
    }

    private fun searchUsers(query: String) {
        val url = "http://20.189.120.53/postpound/search_user.php"
        requestQueue.cancelAll("USER_SEARCH")
        binding.btnSearch.isEnabled = false

        val stringRequest = object : StringRequest(
            Method.POST,
            url,
            { response ->
                binding.btnSearch.isEnabled = true
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val listType = object : TypeToken<ArrayList<ClassUserSearch>>() {}.type
                        val users: ArrayList<ClassUserSearch> = Gson().fromJson(dataArray, listType)

                        searchedUsers.clear()
                        searchedUsers.addAll(users)
                        userSearchAdapter.notifyDataSetChanged()

                        if (users.isEmpty()) {
                            Toast.makeText(requireContext(), "No users found", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        val msg = jsonObject.optString("message", "No users found")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_SEARCH", "Parse error: ${e.message}")
                }
            },
            { error ->
                binding.btnSearch.isEnabled = true
                Log.e("POSTPOUND_SEARCH", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to search users", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> = hashMapOf(
                "user_id" to currentUserId.toString(),
                "query" to query
            )
        }.apply {
            tag = "USER_SEARCH"
        }

        requestQueue.add(stringRequest)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        requestQueue.cancelAll("USER_SEARCH")
    }

    companion object {
        private const val ARG_USER_ID = "USER_ID_KEY"

        fun newInstance(userId: Int = 1): SearchUserFragment {
            return SearchUserFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER_ID, userId)
                }
            }
        }
    }
}