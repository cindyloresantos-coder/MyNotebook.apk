package com.mynotebook.model

data class LoginResponse(
    val mensaje: String,
    val usuario: User,
    val token: String
)

