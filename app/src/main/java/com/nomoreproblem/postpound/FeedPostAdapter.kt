package com.nomoreproblem.postpound

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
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
            .load(post.imageUrl)
            .fit()
            .centerCrop()
            .into(holder.binding.imgReelMedia)

        holder.binding.btnLike.setOnClickListener {
            post.isLiked = !post.isLiked

            if (post.isLiked) {
                post.likes += 1
            } else {
                post.likes -= 1
            }

            holder.binding.txtLikeCount.text = "${post.likes} likes"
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