package com.example.guide_app.entities

data class UpdateUsernameRequest(
    val currentUsername: String,
    val newUsername: String
)

data class UpdateResponse(
    val success: Boolean,
    val message: String
)