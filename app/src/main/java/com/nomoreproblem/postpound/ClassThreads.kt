package com.nomoreproblem.postpound

data class ClassThreads(
    val thread_id: Int,
    val user_id: Int,
    val parent_thread_id: Int?,
    val content: String,
    val created_at: String,
    val username: String,
    val profile_picture: String?,
    var like_count: Int,
    val reply_count: Int,
    var isLiked: Boolean = false
)