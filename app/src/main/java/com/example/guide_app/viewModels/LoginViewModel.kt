package com.example.guide_app.viewModels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.guide_app.api.RetrofitInstance
import com.example.guide_app.entities.LoginUser
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    var user = mutableStateOf(LoginUser(username = "", password = ""))
    var isButtonEnabled = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var isLoading = mutableStateOf(false)

    fun loginUser(onSuccess: (String) -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                val response = RetrofitInstance.authApi.login(user.value)
                if (response.isSuccessful && response.body() != null) {
                    val token = response.body()!!.token
                    onSuccess(token)
                } else {
                    val message = when (response.code()) {
                        401 -> "Login failed. Please check your credentials."
                        in 500..599 -> "Server error. Please try again later."
                        else -> "Login failed with status code ${response.code()}."
                    }
                    errorMessage.value = message
                    onError(message)
                }
            } catch (e: Exception) {
                val message = when {
                    e.message?.contains("failed to connect", true) == true ||
                            e.message?.contains("unable to resolve host", true) == true ->
                        "Server is not responding. Try again later."
                    e.message?.contains("timeout", true) == true ->
                        "Request timed out. Please try again."
                    else ->
                        "Unexpected error: ${e.message ?: "Unknown error"}"
                }
                errorMessage.value = message
                onError(message)
            } finally {
                isLoading.value = false
            }
        }
    }

    fun onUsernameChange(newUsername: String) {
        user.value = user.value.copy(username = newUsername)
        checkButtonEnabled()
    }

    fun onPasswordChange(newPassword: String) {
        user.value = user.value.copy(password = newPassword)
        checkButtonEnabled()
    }

    private fun checkButtonEnabled() {
        isButtonEnabled.value = user.value.username.isNotBlank() && user.value.password.isNotBlank()
    }
}