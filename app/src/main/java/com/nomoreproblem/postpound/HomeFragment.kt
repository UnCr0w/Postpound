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
    private val samplePosts = ArrayList<FeedPost>()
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

        feedAdapter = FeedPostAdapter(samplePosts)
        binding.rvReels.layoutManager = LinearLayoutManager(activity)
        binding.rvReels.setHasFixedSize(true)
        binding.rvReels.adapter = feedAdapter
    }

    override fun onResume() {
        super.onResume()
        fetchPosts()
    }

    private fun fetchPosts() {
        // Remember to change url based on your url
//        val url = "http://10.0.2.2/postpound/get_post.php"
        val url = "http://20.189.120.53/postpound/get_post.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<FeedPost>>() {}.type
                        val fetchedPosts: ArrayList<FeedPost> = gson.fromJson(dataArray, listType)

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
        )

        queue.add(stringRequest)
    }

    companion object {
        fun newInstance(account: ClassUsers?): HomeFragment {
            return HomeFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MainActivity.ACCOUNT, account)
                }
            }
        }
    }
}