package com.nomoreproblem.postpound

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nomoreproblem.postpound.databinding.ItemChatBinding
import com.squareup.picasso.Picasso

class UserSearchAdapter(
    private val users: ArrayList<ClassUserSearch>,
    private val onUserClick: (ClassUserSearch) -> Unit
) : RecyclerView.Adapter<UserSearchAdapter.UserViewHolder>() {

    inner class UserViewHolder(
        private val binding: ItemChatBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: ClassUserSearch) {
            binding.userName.text = user.username
            binding.latestMessage.text = "Tap to message"

            if (!user.avatar.isNullOrBlank()) {
                Picasso.get()
                    .load(user.avatar)
                    .placeholder(R.mipmap.ic_launcher_round)
                    .error(R.mipmap.ic_launcher_round)
                    .into(binding.profile)
            } else {
                binding.profile.setImageResource(R.mipmap.ic_launcher_round)
            }

            binding.cardChat.setOnClickListener {
                onUserClick(user)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemChatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(users[position])
    }

    override fun getItemCount(): Int = users.size
}