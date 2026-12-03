package com.nomoreproblem.postpound

import com.google.gson.annotations.SerializedName

data class ClassUserSearch(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("username") val username: String,
    @SerializedName("avatar") val avatar: String? = null
)