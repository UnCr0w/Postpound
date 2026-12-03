package com.nomoreproblem.postpound

import android.os.Bundle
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
import com.nomoreproblem.postpound.databinding.FragmentSearchBinding
import org.json.JSONObject

class SearchFragment : Fragment() {

    private lateinit var binding: FragmentSearchBinding
    private val postList = ArrayList<FeedPost>()
    private lateinit var postAdapter: FeedPostAdapter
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
        binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        postAdapter = FeedPostAdapter(postList)
        binding.rvSearchResults.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSearchResults.adapter = postAdapter

        binding.btnTabPosts.setOnClickListener {
            binding.txtSearchResult.text = "Enter a keyword above to search posts."
        }

        binding.btnTabAccounts.setOnClickListener {
            binding.txtSearchResult.text = "Enter a keyword above to search users"
        }

        binding.btnSearch.setOnClickListener {
            val query = binding.editSearch.text.toString().trim()
            if (query.isEmpty()) {
                binding.txtSearchResult.text = "Please type something to search."
            } else {
                searchPosts(query)
            }
        }
    }

    private fun searchPosts(query: String) {
        binding.txtSearchResult.text = "Searching posts..."
        val url = "http://20.189.120.53/postpound/get_post.php"
        val queue = Volley.newRequestQueue(requireContext())

        val request = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                postList.clear()
                val json = JSONObject(response)

                if (json.optString("result") == "SUCCESS") {
                    val dataArray = json.getJSONArray("data")
                    for (i in 0 until dataArray.length()) {
                        val item = dataArray.getJSONObject(i)
                        val caption = item.getString("caption")
                        val location = item.getString("location")
                        val username = item.optString(
                            "username",
                            "User ${item.getInt("user_id")}"
                        )

                        if (caption.contains(query, ignoreCase = true) ||
                            location.contains(query, ignoreCase = true) ||
                            username.contains(query, ignoreCase = true)
                        ) {
                            val post = FeedPost(
                                item.getInt("post_id"),
                                username,
                                location,
                                item.getString("image_url"),
                                caption,
                                item.getInt("likes"),
                                item.getBoolean("isLiked")
                            )
                            postList.add(post)
                        }
                    }
                    postAdapter.notifyDataSetChanged()
                    binding.txtSearchResult.text = if (postList.isEmpty()) {
                        "No posts found for \"$query\"."
                    } else {
                        "Found ${postList.size} post(s):"
                    }
                } else {
                    postAdapter.notifyDataSetChanged()
                    binding.txtSearchResult.text = json.optString("message", "No data found")
                }
            },
            { error ->
                binding.txtSearchResult.text = "Network error: ${error.message}"
                Toast.makeText(requireContext(), "Failed to connect", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(request)
    }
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