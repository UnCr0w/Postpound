package com.nomoreproblem.postpound

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ClassChats(
    @SerializedName("chat_id") var id: Int,
    @SerializedName("sender_id") var senderId: Int,
    @SerializedName("sender_name") var senderName: String,
    @SerializedName("receiver_id") var receiverId: Int,
    @SerializedName("receiver_name") var receiverName: String,
    @SerializedName("message") var message: String,
    @SerializedName("sent_at") var sentAt: String,
    @SerializedName("edited_at") var editedAt: String? = null,
    @SerializedName("read_at") var readAt: String? = null,
    @SerializedName("sender_avatar") val senderAvatar: String? = null,
    @SerializedName("receiver_avatar") val receiverAvatar: String? = null
) : Serializable