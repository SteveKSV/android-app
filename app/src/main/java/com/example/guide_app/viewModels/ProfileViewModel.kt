package com.example.guide_app.viewModels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.guide_app.api.RetrofitInstance
import com.example.guide_app.entities.UpdateUsernameRequest
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val _username = mutableStateOf("")
    val username: State<String> get() = _username

    val isLoading = mutableStateOf(false)
    val errorMessage = mutableStateOf<String?>(null)
    val successMessage = mutableStateOf<String?>(null)

    fun updateUsername(newUsername: String) {
        _username.value = newUsername
    }

    fun updateUser(
        newUsername: String,
        onSuccess: () -> Unit = {},
        onError: () -> Unit = {}
    ) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            successMessage.value = null
            try {
                val response = RetrofitInstance.authApi.updateUsername(
                    UpdateUsernameRequest(_username.value, newUsername)
                )
                if (response.isSuccessful && response.body()?.success == true) {
                    _username.value = newUsername
                    successMessage.value = response.body()?.message ?: "Username updated."
                    onSuccess()
                } else {
                    errorMessage.value = response.body()?.message ?: "Update failed."
                    onError()
                }
            } catch (e: Exception) {
                val message = when {
                    e.message?.contains("failed to connect", true) == true -> "Server is not available."
                    e.message?.contains("timeout", true) == true -> "Request timed out."
                    else -> "Unexpected error: ${e.message}"
                }
                errorMessage.value = message
                onError()
            } finally {
                isLoading.value = false
            }
        }
    }
}
