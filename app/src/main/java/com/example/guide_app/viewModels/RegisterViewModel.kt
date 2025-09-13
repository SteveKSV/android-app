package com.example.guide_app.viewModels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.guide_app.api.RetrofitInstance
import com.example.guide_app.entities.RegisterUser
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class RegisterViewModel : ViewModel() {
    var user = mutableStateOf(RegisterUser(username = "", password = "", birthDate = "", acceptedPrivacyPolicy = false))
    var isBirthDateValid = mutableStateOf(true)
    var isButtonEnabled = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    private val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    var isLoading = mutableStateOf(false)

    fun registerUser(onSuccess: () -> Unit, onError: (String) -> Unit) {
        isLoading.value = true
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.authApi.register(user.value)
                if (response.isSuccessful && response.body()?.success == true) {
                    errorMessage.value = null
                    onSuccess()
                } else {
                    val message = response.body()?.message ?: when (response.code()) {
                        400 -> "Bad request. Check your data."
                        500 -> "Server error during registration."
                        else -> "Unknown error occurred. Code: ${response.code()}"
                    }
                    errorMessage.value = message
                    onError(message)
                }
            } catch (e: Exception) {
                val errorMessage = when {
                    e.message?.contains("failed to connect", ignoreCase = true) == true ||
                            e.message?.contains("timeout", ignoreCase = true) == true -> {
                        "Server is not responding. Please try again later."
                    }
                    else -> "Unexpected error: ${e.message}"
                }
                onError(errorMessage)
            }
            finally {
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

    fun onBirthDateChange(newDate: String) {
        user.value = user.value.copy(birthDate = newDate)
        isBirthDateValid.value = validateDate(newDate)
        checkButtonEnabled()
    }

    fun onPrivacyPolicyChange(isChecked: Boolean) {
        user.value = user.value.copy(acceptedPrivacyPolicy = isChecked)
        checkButtonEnabled()
    }

    private fun checkButtonEnabled() {
        isButtonEnabled.value = user.value.username.isNotBlank() &&
                user.value.password.isNotBlank() &&
                user.value.birthDate!!.isNotBlank() &&
                isBirthDateValid.value &&
                user.value.acceptedPrivacyPolicy
    }

    private fun validateDate(date: String): Boolean {
        return try {
            dateFormat.isLenient = false
            val parsedDate = dateFormat.parse(date)

            val today = Calendar.getInstance()
            today.set(Calendar.HOUR_OF_DAY, 0)
            today.set(Calendar.MINUTE, 0)
            today.set(Calendar.SECOND, 0)
            today.set(Calendar.MILLISECOND, 0)

            val inputDate = Calendar.getInstance()
            if (parsedDate != null) {
                inputDate.time = parsedDate
            }

            !inputDate.after(today)
        } catch (e: Exception) {
            false
        }
    }
}