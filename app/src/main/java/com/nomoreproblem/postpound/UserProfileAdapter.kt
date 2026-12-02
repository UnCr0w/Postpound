package com.nomoreproblem.postpound

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nomoreproblem.postpound.databinding.ItemPostGridBinding
import com.nomoreproblem.postpound.databinding.ItemReelBinding

class UserProfileAdapter (
    private val posts: ArrayList<ClassFeedPost>? = null
)
    : RecyclerView.Adapter<UserProfileAdapter.PostViewHolder>()  {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    class PostViewHolder(val binding: ItemPostGridBinding) :
        RecyclerView.ViewHolder(binding.root)
}