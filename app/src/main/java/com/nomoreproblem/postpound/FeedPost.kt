package com.nomoreproblem.postpound

data class FeedPost(
    var post_id: Int,
    var username: String,
    var location: String,
    var image_url: String,
    var caption: String,
    var likes: Int,
    var isLiked: Boolean
)