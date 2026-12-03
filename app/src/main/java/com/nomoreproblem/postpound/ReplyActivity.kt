package com.nomoreproblem.postpound

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.ActivityReplyBinding
import org.json.JSONObject

class ReplyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReplyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReplyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Read data passed via Intent extras
        val parentThreadId = intent.getIntExtra("parent_thread_id", -1)
        val userId = intent.getIntExtra("user_id", -1)
        val targetUsername = intent.getStringExtra("username")
        val targetContent = intent.getStringExtra("content")

        binding.txtReplyTargetUser.text = targetUsername
        binding.txtReplyTargetContent.text = targetContent

        binding.btnCancelReply.setOnClickListener {
            finish()
        }

        binding.btnSubmitReply.setOnClickListener {
            val replyText = binding.editTxtReplyContent.text.toString().trim()

            if (replyText.isEmpty()) {
                Toast.makeText(this, "Reply cannot be empty", Toast.LENGTH_SHORT).show()
            } else if (parentThreadId != -1 && userId != -1) {
                sendReply(userId, parentThreadId, replyText)
            }
        }
    }

    private fun sendReply(userId: Int, parentThreadId: Int, content: String) {
        val url = "http://20.189.120.53/postpound/create_thread.php"
        val queue = Volley.newRequestQueue(this)

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        setResult(RESULT_OK)
                        finish()
                    } else {
                        val msg = jsonObject.optString("message", "Failed to post reply")
                        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(this, "Failed to connect to server", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                return hashMapOf(
                    "user_id" to userId.toString(),
                    "parent_thread_id" to parentThreadId.toString(),
                    "content" to content
                )
            }
        }

        queue.add(stringRequest)
    }
}