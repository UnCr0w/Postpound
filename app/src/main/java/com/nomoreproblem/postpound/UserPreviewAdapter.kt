package com.nomoreproblem.postpound

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nomoreproblem.postpound.FeedPostAdapter.PostViewHolder
import com.nomoreproblem.postpound.databinding.ItemChatBinding
import com.squareup.picasso.Picasso

class UserPreviewAdapter(
    private val users: ArrayList<ClassUsers>,
    private val onUserClick: (ClassUsers?) -> Unit
) : RecyclerView.Adapter<UserPreviewAdapter.UserPreviewViewHolder> (){
    class UserPreviewViewHolder(val binding: ItemChatBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserPreviewViewHolder {
        val binding = ItemChatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserPreviewViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UserPreviewViewHolder,
        position: Int
    ) {
        var user = users[position]

        Picasso.get()
            .load(user.profile_picture)
            .fit()
            .centerCrop()
            .into(holder.binding.profile)

        holder.binding.userName.setText(user.username)
        holder.binding.latestMessage.setText(user.bio)

        holder.binding.cardChat.setOnClickListener {
            onUserClick(user)
        }
    }

    override fun getItemCount(): Int {
        return users.size
    }
}