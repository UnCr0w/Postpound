package com.nomoreproblem.postpound

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.ItemThreadsBinding
import com.squareup.picasso.Picasso

class ThreadAdapter(
    private val threads: ArrayList<ClassThreads>,
    private val onThreadClick: (ClassThreads) -> Unit
) : RecyclerView.Adapter<ThreadAdapter.ThreadViewHolder>() {

    class ThreadViewHolder(val binding: ItemThreadsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ThreadViewHolder {
        val binding = ItemThreadsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ThreadViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ThreadViewHolder, position: Int) {
        val thread = threads[position]

        holder.binding.tvThreadUsername.text = thread.username
        holder.binding.txtThreadTime.text = thread.created_at
        holder.binding.tvThreadContent.text = thread.content
        holder.binding.txtThreadLikes.text = thread.like_count.toString()
        holder.binding.txtThreadReplies.text = thread.reply_count.toString()

        // Indent replies so they sit nested under the main post
        if (thread.parent_thread_id != null) {
            holder.itemView.setPadding(80, 16, 16, 16)
        } else {
            holder.itemView.setPadding(16, 16, 16, 16)
        }

        // Open ReplyActivity when a thread is tapped
        holder.itemView.setOnClickListener {
            onThreadClick(thread)
        }

        if (!thread.profile_picture.isNullOrEmpty()) {
            Picasso.get()
                .load(thread.profile_picture)
                .fit()
                .centerCrop()
                .into(holder.binding.imgThreadAvatar)
        }

        holder.binding.btnThreadLike.setOnClickListener {
            thread.isLiked = !thread.isLiked

            val isLikedValue: String
            if (thread.isLiked) {
                thread.like_count += 1
                isLikedValue = "1"
            } else {
                thread.like_count -= 1
                isLikedValue = "0"
            }

            holder.binding.txtThreadLikes.text = thread.like_count.toString()

            val q = Volley.newRequestQueue(holder.itemView.context)
            val url = "http://20.189.120.53/postpound/set_thread_likes.php"
            val stringRequest = object : StringRequest(
                Request.Method.POST,
                url,
                Response.Listener {
                    Log.d("cekparams", it)
                },
                Response.ErrorListener {
                    Log.d("cekparams", it.message.toString())
                }
            ) {
                override fun getParams() = hashMapOf(
                    "id" to threads[holder.adapterPosition].thread_id.toString(),
                    "isLiked" to isLikedValue
                )
            }

            q.add(stringRequest)
        }
    }

    override fun getItemCount(): Int {
        return threads.size
    }
}