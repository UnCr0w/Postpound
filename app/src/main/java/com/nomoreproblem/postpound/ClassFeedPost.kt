package com.nomoreproblem.postpound

data class ClassFeedPost(
    var post_id: Int,
    var user_id: Int,
    var caption: String,
    var location: String,
    var image_url: String,
    var likes: Int,
    var created_at: String,
    var updated_at: String
)