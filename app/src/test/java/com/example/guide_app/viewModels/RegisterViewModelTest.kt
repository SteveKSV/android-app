package com.example.guide_app.viewModels

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class RegisterViewModelTest {
    private lateinit var viewModel: RegisterViewModel

    @Before
    fun setup() {
        viewModel = RegisterViewModel()
    }

    @Test
    fun `birth date validation should fail for future date`() {
        viewModel.onBirthDateChange("31.12.2099")
        assertFalse(viewModel.isBirthDateValid.value)
    }

    @Test
    fun `button should be enabled only when all fields are valid`() {
        viewModel.onUsernameChange("newuser")
        viewModel.onPasswordChange("password123")
        viewModel.onBirthDateChange("01.01.2000")
        viewModel.onPrivacyPolicyChange(true)
        assertTrue(viewModel.isButtonEnabled.value)
    }
}
