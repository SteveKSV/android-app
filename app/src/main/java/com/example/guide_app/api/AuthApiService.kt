package com.example.guide_app.api

import com.example.guide_app.entities.ApiResponse
import com.example.guide_app.entities.AuthResponse
import com.example.guide_app.entities.LoginUser
import com.example.guide_app.entities.RegisterUser
import com.example.guide_app.entities.UpdateResponse
import com.example.guide_app.entities.UpdateUsernameRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.PUT

interface AuthApiService {
    @POST("/auth/register")
    suspend fun register(@Body user: RegisterUser): Response<ApiResponse>

    @POST("/auth/login")
    suspend fun login(@Body user: LoginUser): Response<AuthResponse>

    @PUT("auth/update-username")
    suspend fun updateUsername(@Body payload: UpdateUsernameRequest): Response<UpdateResponse>
}