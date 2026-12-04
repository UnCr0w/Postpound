package com.nomoreproblem.postpound

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.ActivityChatDetailBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class ChatDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatDetailBinding
    private lateinit var detailAdapter: ChatDetailAdapter
    private val messages = ArrayList<ClassChats>()

    private var currentUserId: Int = 1
    private var otherUserId: Int = -1
    private var otherUserName: String = ""
    private var otherUserAvatar: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentUserId = intent.getIntExtra("CURRENT_USER_ID", 1)
        otherUserId = intent.getIntExtra("OTHER_USER_ID", -1)
        otherUserName = intent.getStringExtra("OTHER_USER_NAME") ?: "User"
        otherUserAvatar = intent.getStringExtra("OTHER_USER_AVATAR")

        setupHeader()
        setupRecyclerView()
        setupChatBar()
        fetchConversation()
    }

    private fun setupHeader() {
        binding.headerUsername.text = otherUserName
        binding.btnBack.setOnClickListener { finish() }

        if (!otherUserAvatar.isNullOrBlank()) {
            Picasso.get()
                .load(otherUserAvatar)
                .placeholder(R.mipmap.ic_launcher_round)
                .error(R.mipmap.ic_launcher_round)
                .into(binding.headerProfile)
        } else {
            binding.headerProfile.setImageResource(R.mipmap.ic_launcher_round)
        }
    }

    private fun setupRecyclerView() {
        detailAdapter = ChatDetailAdapter(messages, currentUserId)
        val layoutManager = LinearLayoutManager(this).apply {
            stackFromEnd = true
        }
        binding.messages.layoutManager = layoutManager
        binding.messages.adapter = detailAdapter
    }

    private fun setupChatBar() {
        binding.addMessage.setOnClickListener {
            binding.addMessage.requestFocus()
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.addMessage, InputMethodManager.SHOW_IMPLICIT)
        }

        binding.addMessage.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                attemptSendMessage()
                true
            } else {
                false
            }
        }

        binding.btnSend.setOnClickListener {
            attemptSendMessage()
        }
    }

    private fun attemptSendMessage() {
        val text = binding.addMessage.text.toString().trim()
        if (text.isEmpty() || otherUserId == -1) return

        binding.btnSend.isEnabled = false
        sendMessageToServer(text)
    }

    private fun fetchConversation() {
        val url = "http://20.189.120.53/postpound/get_chat_detail.php"
        val queue = Volley.newRequestQueue(this)

        val request = object : StringRequest(
            Method.POST,
            url,
            { response ->
                try {
                    val json = JSONObject(response)
                    if (json.getString("result").lowercase() == "success") {
                        val dataArray = json.getJSONArray("data").toString()
                        val listType = object : TypeToken<ArrayList<ClassChats>>() {}.type
                        val fetched: ArrayList<ClassChats> = Gson().fromJson(dataArray, listType)

                        messages.clear()
                        messages.addAll(fetched)
                        detailAdapter.notifyDataSetChanged()
                        if (messages.isNotEmpty()) {
                            binding.messages.scrollToPosition(messages.size - 1)
                        }
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_DETAIL", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_DETAIL", "Volley error: ${error.message}")
                Toast.makeText(this, "Failed to load messages", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> = hashMapOf(
                "user_id" to currentUserId.toString(),
                "other_user_id" to otherUserId.toString()
            )
        }

        queue.add(request)
    }

    private fun sendMessageToServer(messageText: String) {
        val url = "http://20.189.120.53/postpound/send_chat.php"
        val queue = Volley.newRequestQueue(this)

        val request = object : StringRequest(
            Method.POST,
            url,
            { response ->
                binding.btnSend.isEnabled = true
                try {
                    val json = JSONObject(response)
                    if (json.getString("result").lowercase() == "success") {
                        binding.addMessage.text.clear()
                        fetchConversation()
                    } else {
                        val msg = json.optString("message", "Failed to send")
                        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_SEND", "Parse error: ${e.message}")
                }
            },
            { error ->
                binding.btnSend.isEnabled = true
                Log.e("POSTPOUND_SEND", "Volley error: ${error.message}")
                Toast.makeText(this, "Failed to send message", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> = hashMapOf(
                "sender_id" to currentUserId.toString(),
                "receiver_id" to otherUserId.toString(),
                "message" to messageText
            )
        }

        queue.add(request)
    }
}