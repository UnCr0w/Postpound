package com.nomoreproblem.postpound

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.FragmentChatBinding
import org.json.JSONObject

class ChatFragment : Fragment() {

    private lateinit var binding: FragmentChatBinding
    private lateinit var chatAdapter: ChatAdapter
    private lateinit var requestQueue: RequestQueue

    private val chats = ArrayList<ClassChats>()
    private var account: ClassUsers? = null
    private val currentUserId: Int  get() = account?.user_id ?: -1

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
        binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requestQueue = Volley.newRequestQueue(requireContext())

        chatAdapter = ChatAdapter(chats, currentUserId) { selectedChat ->
            val isSentByMe = selectedChat.senderId == currentUserId
            val otherUserId = if (isSentByMe) selectedChat.receiverId else selectedChat.senderId
            val otherUserName = if (isSentByMe) selectedChat.receiverName else selectedChat.senderName
            val otherUserAvatar = if (isSentByMe) selectedChat.receiverAvatar else selectedChat.senderAvatar

            val intent = Intent(requireContext(), ChatDetailActivity::class.java).apply {
                putExtra("CURRENT_USER_ID", currentUserId)
                putExtra("OTHER_USER_ID", otherUserId)
                putExtra("OTHER_USER_NAME", otherUserName)
                putExtra("OTHER_USER_AVATAR", otherUserAvatar)
            }
            startActivity(intent)
        }

        binding.recycleView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
            adapter = chatAdapter
        }

        binding.btnSearchBar.setOnClickListener {
            openSearchUserFragment()
        }
    }

    override fun onResume() {
        super.onResume()
        fetchChats()
    }

    private fun openSearchUserFragment() {
        val searchFragment = SearchUserFragment.newInstance(currentUserId)
        requireActivity().supportFragmentManager.beginTransaction()
            .add(android.R.id.content, searchFragment)
            .addToBackStack(null)
            .commit()
    }

    private fun fetchChats() {
        val url = "http://20.189.120.53/postpound/get_chat.php"

        val stringRequest = object : StringRequest(
            Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val listType = object : TypeToken<ArrayList<ClassChats>>() {}.type
                        val fetchedChats: ArrayList<ClassChats> = Gson().fromJson(dataArray, listType)

                        val uniqueUserChats = fetchedChats
                            .sortedByDescending { it.id }
                            .distinctBy { chat ->
                                if (chat.senderId == currentUserId) chat.receiverId else chat.senderId
                            }

                        chats.clear()
                        chats.addAll(uniqueUserChats)
                        chatAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No chats found")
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
                val params = HashMap<String, String>()
                if (currentUserId != -1) {
                    params["user_id"] = currentUserId.toString()
                }
                return params
            }
        }

        requestQueue.add(stringRequest)
    }

    companion object {
        fun newInstance(account: ClassUsers?): ChatFragment {
            return ChatFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MainActivity.ACCOUNT, MainActivity.account)
                }
            }
        }
    }
}