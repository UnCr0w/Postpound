package com.nomoreproblem.postpound

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nomoreproblem.postpound.databinding.ItemChatBinding
import com.squareup.picasso.Picasso

class ChatAdapter(
    private val chats: ArrayList<ClassChats>,
    private val currentUserId: Int,
    private val onItemClick: ((ClassChats) -> Unit)? = null
) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    inner class ChatViewHolder(
        private val binding: ItemChatBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(chat: ClassChats) {
            val isSentByMe = chat.senderId == currentUserId

            val otherUserName = if (isSentByMe) chat.receiverName else chat.senderName
            val otherUserAvatar = if (isSentByMe) chat.receiverAvatar else chat.senderAvatar

            binding.userName.text = otherUserName
            binding.latestMessage.text = if (isSentByMe) "You: ${chat.message}" else chat.message

            if (!otherUserAvatar.isNullOrBlank()) {
                Picasso.get()
                    .load(otherUserAvatar)
                    .placeholder(R.mipmap.ic_launcher_round)
                    .error(R.mipmap.ic_launcher_round)
                    .into(binding.profile)
            } else {
                binding.profile.setImageResource(R.mipmap.ic_launcher_round)
            }

            binding.root.setOnClickListener {
                onItemClick?.invoke(chat)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(chats[position])
    }

    override fun getItemCount(): Int = chats.size
}