package com.mynotebook.network

import com.mynotebook.model.LoginRequest
import com.mynotebook.model.LoginResponse
import com.mynotebook.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("api/users/register")
    suspend fun registerUser(
        @Body user: User
    ): Response<User>

    @POST("api/users/login")
    suspend fun loginUser(
        @Body loginRequest: LoginRequest
    ): Response<LoginResponse>

    @GET("api/users")
    suspend fun getUsers(): Response<List<User>>
}

