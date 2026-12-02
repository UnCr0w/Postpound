package com.nomoreproblem.postpound
import java.io.Serializable

data class ChatLists(val user: ClassUsers, val chat: ClassChats) : Serializable{
    override fun toString() =   user.username
}
