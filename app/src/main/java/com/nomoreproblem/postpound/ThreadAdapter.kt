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
    private val userLike: ArrayList<Int>? = null,
    private val currentUserId: Int,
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
        var isLiked = userLike?.contains(thread.thread_id) == true

        holder.binding.tvThreadUsername.text = thread.username
        holder.binding.txtThreadTime.text = thread.created_at
        holder.binding.tvThreadContent.text = thread.content
        holder.binding.txtThreadLikes.text = thread.like_count.toString()
        holder.binding.txtThreadReplies.text = thread.reply_count.toString()

        if (thread.parent_thread_id != null) {
            holder.itemView.setPadding(80, 16, 16, 16)
        } else {
            holder.itemView.setPadding(16, 16, 16, 16)
        }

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

        // Sync initial heart icon with the user's saved likes
        if (isLiked) {
            holder.binding.btnThreadLike.setImageResource(R.drawable.baseline_favorite_24)
        } else {
            holder.binding.btnThreadLike.setImageResource(R.drawable.baseline_favorite_border_24)
        }

        holder.binding.btnThreadLike.setOnClickListener {
            isLiked = !isLiked
            val q = Volley.newRequestQueue(holder.itemView.context)
            val url: String

            if (isLiked) {
                thread.like_count += 1
                userLike?.add(thread.thread_id)
                url = "http://20.189.120.53/postpound/insert_thread_likes.php"
                holder.binding.btnThreadLike.setImageResource(R.drawable.baseline_favorite_24)
            } else {
                thread.like_count = maxOf(0, thread.like_count - 1)
                userLike?.remove(thread.thread_id)
                url = "http://20.189.120.53/postpound/delete_thread_likes.php"
                holder.binding.btnThreadLike.setImageResource(R.drawable.baseline_favorite_border_24)
            }

            holder.binding.txtThreadLikes.text = thread.like_count.toString()

            val stringRequest = object : StringRequest(
                Request.Method.POST,
                url,
                Response.Listener { Log.d("cekparams", it) },
                Response.ErrorListener { Log.d("cekparams", it.message.toString()) }
            ) {
                override fun getParams() = hashMapOf(
                    "user_id" to (MainActivity.account?.user_id ?: currentUserId).toString(),
                    "thread_id" to thread.thread_id.toString()
                )

            }
            q.add(stringRequest)
        }
    }

    override fun getItemCount(): Int {
        return threads.size
    }
}