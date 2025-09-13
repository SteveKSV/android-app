package com.example.guide_app.entities

data class AuthResponse(
    val token: String
)

data class ApiResponse(
    val success: Boolean,
    val message: String
)