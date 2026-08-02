package com.mynotebook.repository

import com.mynotebook.model.LoginRequest
import com.mynotebook.model.User
import com.mynotebook.network.RetrofitClient

class UserRepository {

    suspend fun login(loginRequest: LoginRequest) =
        RetrofitClient.apiService.loginUser(loginRequest)

    suspend fun register(user: User) =
        RetrofitClient.apiService.registerUser(user)

    suspend fun getUsers() =
        RetrofitClient.apiService.getUsers()
}

