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
import com.nomoreproblem.postpound.databinding.FragmentHomeBinding
import org.json.JSONObject

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var feedAdapter: FeedPostAdapter

    private val samplePosts = ArrayList<ClassFeedPost>()
    private val sampleUsers = ArrayList<ClassUsers>()
    private val userLike = ArrayList<Int>()
    private var account: ClassUsers? = null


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
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fetchUsers()
        fetchPosts()
        fetchUserLike()

        binding.fabNewPost.setOnClickListener {
            var createPostFragment = CreatePostFragment.newInstance(account)
            requireActivity().supportFragmentManager.beginTransaction().apply {
                replace(R.id.fragmentContainer, createPostFragment)
                addToBackStack(null)
                commit()
            }
        }

        feedAdapter = FeedPostAdapter(
            samplePosts,
            sampleUsers,
            userLike
        ) { user ->
            onUserClick(user)
        }
        binding.rvReels.layoutManager = LinearLayoutManager(activity)
        binding.rvReels.setHasFixedSize(true)
        binding.rvReels.adapter = feedAdapter
    }

    override fun onResume() {
        super.onResume()
        fetchUsers()
        fetchPosts()
        fetchUserLike()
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

                        sampleUsers.clear()
                        sampleUsers.addAll(fetchedUsers)
                        feedAdapter.notifyDataSetChanged()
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

    private fun fetchPosts() {
        // Remember to change url based on your url
//        val url = "http://10.0.2.2/postpound/get_post.php"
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

                        samplePosts.clear()
                        samplePosts.addAll(fetchedPosts)
                        feedAdapter.notifyDataSetChanged()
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
                "account_id" to account?.user_id.toString()
            )
        }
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

                        userLike.clear()
                        userLike.addAll(fetchedPostLike)
                        feedAdapter.notifyDataSetChanged()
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
                "user_id" to account?.user_id.toString()
            )
        }
        queue.add(stringRequest)
    }

    public fun onUserClick(user: ClassUsers?) {
        var detailUser = UserFragment.newInstance(user, userLike)

        requireActivity().supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragmentContainer, detailUser)
            addToBackStack(null)
            commit()
        }
    }

    companion object {
        fun newInstance(account: ClassUsers?): HomeFragment {
            return HomeFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MainActivity.ACCOUNT, MainActivity.account)
                }
            }
        }
    }
}