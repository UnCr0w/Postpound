package com.nomoreproblem.postpound
import java.io.Serializable

class ClassUsers (
    var user_id: Int,
    var username: String,
    var email: String,
    var date_of_birth: String,
    var password: String,
    var bio: String,
    var followers: Int,
    var following: Int,
    var profile_picture: String,
    var created_at: String,
    var updated_at: String
) : Serializable
