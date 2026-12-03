package com.nomoreproblem.postpound

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.FragmentThreadsBinding
import org.json.JSONObject

class ThreadsFragment : Fragment() {

    private lateinit var binding: FragmentThreadsBinding
    private lateinit var threadAdapter: ThreadAdapter
    private val threadList = ArrayList<ClassThreads>()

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

        val currentUser = (activity as? MainActivity)?.account
        binding.txtViewCurrentUsername.text = currentUser?.username ?: "User"

        threadAdapter = ThreadAdapter(threadList)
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
            override fun getParams() = hashMapOf(
                "user_id" to userId.toString(),
                "content" to content
            )
        }

        queue.add(stringRequest)
    }
}