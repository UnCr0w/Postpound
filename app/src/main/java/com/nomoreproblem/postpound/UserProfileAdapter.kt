package com.nomoreproblem.postpound

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.FeedPostAdapter.PostViewHolder
import com.nomoreproblem.postpound.databinding.ItemPostGridBinding
import com.nomoreproblem.postpound.databinding.ItemReelBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class UserProfileAdapter (
    private val posts: ArrayList<ClassFeedPost>,
    private val userLike: ArrayList<Int>?,
    private val onPostClick: (ArrayList<ClassFeedPost>?, ClassFeedPost?, Int) -> Unit
) : RecyclerView.Adapter<UserProfileAdapter.PostViewHolder>()  {
    class PostViewHolder(val binding: ItemPostGridBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserProfileAdapter.PostViewHolder {
        val binding = ItemPostGridBinding
            .inflate(
                LayoutInflater.from(parent.context),
                parent,
                false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
        val post = posts[position]

        userLike?.let{
            var i: Int = 0
            while(i < userLike.count()){
                if(userLike[i] == post.post_id){
                    //bikin heart nya merah how?
                    holder.binding.imgHeart.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_24)
                }
                i++
            }
        }

        holder.binding.txtLikes.setText(post.likes.toString())

        Picasso.get()
            .load(post.image_url)
            .fit()
            .centerCrop()
            .into(holder.binding.imgPost)

        holder.binding.imgPost.setOnClickListener {
            onPostClick(posts, post, position)
        }
    }

    override fun getItemCount(): Int {
        return posts.size
    }




}