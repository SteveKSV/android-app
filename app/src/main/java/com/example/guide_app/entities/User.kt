package com.example.guide_app.entities

// Для логіну
data class LoginUser(
    var username: String,
    var password: String
)

// Для реєстрації
data class RegisterUser(
    var username: String,
    var password: String,
    var birthDate: String? = null,
    var acceptedPrivacyPolicy: Boolean = false,
    var roleId: Int = 1
)