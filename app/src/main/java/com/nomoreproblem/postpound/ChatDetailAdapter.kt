package com.nomoreproblem.postpound

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nomoreproblem.postpound.databinding.ItemMessageLeftBinding
import com.nomoreproblem.postpound.databinding.ItemMessageRightBinding

class ChatDetailAdapter(
    private val messages: ArrayList<ClassChats>,
    private val currentUserId: Int
) : RecyclerView.Adapter<ChatDetailAdapter.MessageViewHolder>() {

    companion object {
        private const val VIEW_TYPE_RIGHT = 1
        private const val VIEW_TYPE_LEFT = 2
    }

    sealed class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        abstract fun bind(chat: ClassChats)

        class RightViewHolder(
            private val binding: ItemMessageRightBinding
        ) : MessageViewHolder(binding.root) {
            override fun bind(chat: ClassChats) {
                binding.messageRight.text = chat.message
                binding.readAtRight.text = if (!chat.readAt.isNullOrBlank()) {
                    "Read • ${chat.readAt}"
                } else {
                    "Sent • ${chat.sentAt}"
                }
            }
        }

        class LeftViewHolder(
            private val binding: ItemMessageLeftBinding
        ) : MessageViewHolder(binding.root) {
            override fun bind(chat: ClassChats) {
                binding.messageLeft.text = chat.message
                binding.readAtLeft.text = if (!chat.readAt.isNullOrBlank()) {
                    "Read • ${chat.readAt}"
                } else {
                    "Sent • ${chat.sentAt}"
                }
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].senderId == currentUserId) {
            VIEW_TYPE_RIGHT
        } else {
            VIEW_TYPE_LEFT
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == VIEW_TYPE_RIGHT) {
            val binding = ItemMessageRightBinding.inflate(inflater, parent, false)
            MessageViewHolder.RightViewHolder(binding)
        } else {
            val binding = ItemMessageLeftBinding.inflate(inflater, parent, false)
            MessageViewHolder.LeftViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(messages[position])
    }

    override fun getItemCount(): Int = messages.size
}