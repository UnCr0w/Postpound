package com.nomoreproblem.postpound

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.FragmentThreadsBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class ThreadsFragment : Fragment() {

    private lateinit var binding: FragmentThreadsBinding
    private lateinit var threadAdapter: ThreadAdapter
    private val threadList = ArrayList<ClassThreads>()
    private var account: ClassUsers? = null

    private val userLike = ArrayList<Int>()

    private val replyLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            fetchThreads()
            Snackbar.make(binding.root, "Reply posted", Snackbar.LENGTH_SHORT).show()
        }
    }

    companion object {
        private const val ARG_ACCOUNT = "account"

        fun newInstance(account: ClassUsers?): ThreadsFragment {
            val fragment = ThreadsFragment()
            val args = Bundle()
            args.putSerializable(ARG_ACCOUNT, account)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            account = BundleCompat.getSerializable(it, ARG_ACCOUNT, ClassUsers::class.java)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentThreadsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentUser = account ?: MainActivity.account

        Picasso.get()
            .load(currentUser?.profile_picture)
            .fit()
            .centerCrop()
            .into(binding.imgCurrentUserAvatar)

        binding.txtViewCurrentUsername.text = currentUser?.username ?: "User"

        val avatarUrl = currentUser?.profile_picture
        if (avatarUrl != null && avatarUrl.isNotEmpty()) {
            Picasso.get()
                .load(avatarUrl)
                .placeholder(R.drawable.outline_account_circle_24)
                .error(R.drawable.outline_account_circle_24)
                .fit()
                .centerCrop()
                .into(binding.imgCurrentUserAvatar)
        }

        threadAdapter = ThreadAdapter(threadList, userLike, currentUser?.user_id ?: 0) { selectedThread ->
            if (currentUser != null) {
                var targetParentId = selectedThread.thread_id
                val existingParent = selectedThread.parent_thread_id
                if (existingParent != null) {
                    targetParentId = existingParent
                }

                val intent = Intent(requireContext(), ReplyActivity::class.java)
                intent.putExtra("parent_thread_id", targetParentId)
                intent.putExtra("username", selectedThread.username)
                intent.putExtra("content", selectedThread.content)
                intent.putExtra("user_id", currentUser.user_id)
                replyLauncher.launch(intent)
            }
        }

        binding.rvThreads.layoutManager = LinearLayoutManager(activity)
        binding.rvThreads.setHasFixedSize(true)
        binding.rvThreads.adapter = threadAdapter

        binding.btnPostThread.setOnClickListener {
            val content = binding.editTxtNewThread.text.toString().trim()
            if (content.isNotEmpty() && currentUser != null) {
                postThread(currentUser.user_id, content)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        fetchUserThreadLike()
        fetchThreads()
    }

    private fun fetchThreads() {
        val url = "http://20.189.120.53/postpound/get_threads.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<ClassThreads>>() {}.type
                        val fetchedThreads: ArrayList<ClassThreads> = gson.fromJson(dataArray, listType)

                        threadList.clear()
                        threadList.addAll(fetchedThreads)
                        threadAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No threads found")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to connect to server", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(stringRequest)
    }

    private fun postThread(userId: Int, content: String) {
        val url = "http://20.189.120.53/postpound/create_thread.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        binding.editTxtNewThread.text.clear()
                        fetchThreads()
                    } else {
                        val msg = jsonObject.optString("message", "Failed to post thread")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to connect to server", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                return hashMapOf(
                    "user_id" to userId.toString(),
                    "content" to content
                )
            }
        }

        queue.add(stringRequest)
    }
    private fun fetchUserThreadLike() {
        val currentUserId = (account ?: MainActivity.account)?.user_id ?: return
        val url = "http://20.189.120.53/postpound/get_user_thread_like.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        val dataArray = jsonObject.getJSONArray("data")
                        userLike.clear()
                        for (i in 0 until dataArray.length()) {
                            userLike.add(dataArray.getInt(i))
                        }
                        threadAdapter.notifyDataSetChanged()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
            }
        ) {
            override fun getParams() = hashMapOf(
                "user_id" to currentUserId.toString()
            )
        }

        queue.add(stringRequest)
    }
}