package com.nomoreproblem.postpound

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.FragmentSearchBinding
import org.json.JSONObject

class SearchFragment : Fragment() {

    private lateinit var binding: FragmentSearchBinding
    private val userList = ArrayList<ClassUsers>()
    private val userPostList = ArrayList<ClassUsers>()
    private val postList = ArrayList<ClassFeedPost>()
    private val postLike = ArrayList<Int>()
    private var account: ClassUsers? = null

    //private lateini var userAdapter: ..
    private lateinit var postAdapter: FeedPostAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        account = arguments?.let {
            BundleCompat.getSerializable(it, MainActivity.ACCOUNT, ClassUsers::class.java)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        fetchUsers()
        fetchUserLike()

        postAdapter = FeedPostAdapter(
            postList,
            userPostList,
            postLike
        ) { user ->
            onUserClick(user)
        }

        binding.rvPosts.layoutManager = LinearLayoutManager(activity)
        binding.rvPosts.setHasFixedSize(true)
        binding.rvPosts.adapter = postAdapter

        binding.btnSearch.setOnClickListener {
            //searchUsers()
            searchPosts()
        }
//        binding.rvSearchResults.layoutManager = LinearLayoutManager(requireContext())
//        binding.rvSearchResults.adapter = postAdapter
//
//        binding.btnTabPosts.setOnClickListener {
//            binding.txtSearchResult.text = "Enter a keyword above to search posts."
//        }
//
//        binding.btnTabAccounts.setOnClickListener {
//            binding.txtSearchResult.text = "Enter a keyword above to search users"
//        }
//
//        binding.btnSearch.setOnClickListener {
//            val query = binding.editSearch.text.toString().trim()
//            if (query.isEmpty()) {
//                binding.txtSearchResult.text = "Please type something to search."
//            } else {
//                searchPosts(query)
//            }
//        }
    }

    override fun onResume() {
        super.onResume()
        fetchUsers()
        fetchUserLike()
    }

    private fun searchUsers() {
        val url = "http://20.189.120.53/postpound/get_user.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result").lowercase() == "success") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<ClassUsers>>() {}.type
                        val fetchedUsers: ArrayList<ClassUsers> = gson.fromJson(dataArray, listType)

                        userList.clear()
                        userList.addAll(fetchedUsers)
                        postAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No users found")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to connect to server", Toast.LENGTH_SHORT)
                    .show()
            }
        ) {
            override fun getParams() = hashMapOf(
                "username" to binding.editSearch.text.toString().trim()
            )
        }
        queue.add(stringRequest)
    }

    private fun searchPosts() {
        val url = "http://20.189.120.53/postpound/get_post.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result").lowercase() == "success") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<ClassFeedPost>>() {}.type
                        val fetchedPosts: ArrayList<ClassFeedPost> = gson.fromJson(dataArray, listType)

                        postList.clear()
                        postList.addAll(fetchedPosts)
                        postAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No posts found")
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
            override fun getParams() = hashMapOf(
                "caption" to binding.editSearch.text.toString().trim()
            )
        }
        queue.add(stringRequest)
    }

    private fun fetchUsers() {
        val url = "http://20.189.120.53/postpound/get_user.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result").lowercase() == "success") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<ClassUsers>>() {}.type
                        val fetchedUsers: ArrayList<ClassUsers> = gson.fromJson(dataArray, listType)

                        userPostList.clear()
                        userPostList.addAll(fetchedUsers)
                        postAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No users found")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to connect to server", Toast.LENGTH_SHORT)
                    .show()
            }
        )
        queue.add(stringRequest)
    }

    private fun fetchUserLike() {
        val url = "http://20.189.120.53/postpound/get_user_like.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result").lowercase() == "success") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<Int>>() {}.type
                        val fetchedPostLike: ArrayList<Int> = gson.fromJson(dataArray, listType)

                        postLike.clear()
                        postLike.addAll(fetchedPostLike)
                        postAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No posts like found")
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
            override fun getParams() = hashMapOf(
                "user_id" to MainActivity.account?.user_id.toString()
            )
        }
        queue.add(stringRequest)
    }

    public fun onUserClick(user: ClassUsers?){
        var detailUser = UserFragment.newInstance(user, postLike)

        requireActivity().supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragmentContainer, detailUser)
            addToBackStack(null)
            commit()
        }
    }

//    private fun searchPosts(query: String)  {
//        binding.txtSearchResult.text = "Searching posts..."
//        val url = "http://20.189.120.53/postpound/get_post.php"
//        val queue = Volley.newRequestQueue(requireContext())
//
//        val request = object : StringRequest(
//            Request.Method.POST,
//            url,
//            { response ->
//                postList.clear()
//                val json = JSONObject(response)
//
//                if (json.optString("result").lowercase() == "success") {
//                    val dataArray = json.getJSONArray("data")
//                    for (i in 0 until dataArray.length()) {
//                        val item = dataArray.getJSONObject(i)
//                        val caption = item.getString("caption")
//                        val location = item.getString("location")
//                        val user_id = item.getInt("user_id")
//
//                        if (caption.contains(query, ignoreCase = true) ||
//                            location.contains(query, ignoreCase = true)
//                        ) {
//                            val post = ClassFeedPost(
//                                item.getInt("post_id"),
//                                user_id,
//                                location,
//                                item.getString("image_url"),
//                                caption,
//                                item.getInt("likes"),
//                                item.getString("created_at"),
//                                item.getString("updated_at")
//                            )
//                            postList.add(post)
//                        }
//                    }
//                    postAdapter.notifyDataSetChanged()
//                    binding.txtSearchResult.text = if (postList.isEmpty()) {
//                        "No posts found for \"$query\"."
//                    } else {
//                        "Found ${postList.size} post(s):"
//                    }
//                } else {
//                    postAdapter.notifyDataSetChanged()
//                    binding.txtSearchResult.text = json.optString("message", "No data found")
//                }
//            },
//            { error ->
//                binding.txtSearchResult.text = "Network error: ${error.message}"
//                Toast.makeText(requireContext(), "Failed to connect", Toast.LENGTH_SHORT).show()
//            }
//        ) {}
//
//        queue.add(request)
//    }

//    public fun onUserClick(user: ClassUsers?){
//        var detailUser = UserFragment.newInstance(user)
//
//        requireActivity().supportFragmentManager.beginTransaction().apply {
//            add(R.id.fragmentContainer, detailUser)
//            addToBackStack(null)
//            commit()
//        }
//
//    }
    companion object {
        fun newInstance(account: ClassUsers?): SearchFragment {
            return SearchFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MainActivity.ACCOUNT, account)
                }
            }
        }
    }

}