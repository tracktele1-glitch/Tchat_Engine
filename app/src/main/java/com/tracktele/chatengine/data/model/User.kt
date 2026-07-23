package com.tracktele.chatengine.data.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val photo: String = "",
    val createdAt: Long = 0
)
