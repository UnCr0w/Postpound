package com.nomoreproblem.postpound

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.ItemReelBinding
import com.squareup.picasso.Picasso

class FeedPostAdapter(private val posts: ArrayList<FeedPost>) :
    RecyclerView.Adapter<FeedPostAdapter.PostViewHolder>() {

    class PostViewHolder(val binding: ItemReelBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemReelBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]

        holder.binding.txtUsername.text = post.username
        holder.binding.txtLocation.text = post.location
        holder.binding.txtLikeCount.text = "${post.likes} likes"
        holder.binding.txtCaption.text = "${post.username} ${post.caption}"

        Picasso.get()
            .load(post.image_url)
            .fit()
            .centerCrop()
            .into(holder.binding.imgReelMedia)

        holder.binding.btnLike.setOnClickListener {
            post.isLiked = !post.isLiked

            val isLikedValue: String
            if (post.isLiked) {
                post.likes += 1
                isLikedValue = "1"
            } else {
                post.likes -= 1
                isLikedValue = "0"
            }

            holder.binding.txtLikeCount.text = "${post.likes} likes"

            val q = Volley.newRequestQueue(holder.itemView.context)
            val url = "http://20.189.120.53/postpound/set_likes.php"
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
                    "id" to posts[holder.adapterPosition].post_id.toString(),
                    "isLiked" to isLikedValue
                )
            }

            q.add(stringRequest)
        }

        holder.binding.btnShare.setOnClickListener {
            val sendIntent = Intent()
            sendIntent.action = Intent.ACTION_SEND
            sendIntent.putExtra(Intent.EXTRA_TEXT, "${post.username}: ${post.caption}")
            sendIntent.type = "text/plain"

            val shareIntent = Intent.createChooser(sendIntent, "Share via")
            holder.itemView.context.startActivity(shareIntent)
        }
    }

    override fun getItemCount(): Int {
        return posts.size
    }
}