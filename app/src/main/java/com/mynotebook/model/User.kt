package com.mynotebook.model

import com.google.gson.annotations.SerializedName

data class User(
    val id: Long? = null,

    @SerializedName("first_name")
    val firstName: String,

    @SerializedName("last_name")
    val lastName: String,
    val username: String,
    val email: String,
    val password: String? = null
)