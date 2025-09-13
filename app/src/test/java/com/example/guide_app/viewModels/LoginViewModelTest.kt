package com.example.guide_app.viewModels

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class LoginViewModelTest {

    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {
        viewModel = LoginViewModel()
    }

    @Test
    fun `button is disabled when both fields are empty`() {
        assertFalse(viewModel.isButtonEnabled.value)
    }

    @Test
    fun `button is disabled when only username is entered`() {
        viewModel.onUsernameChange("testUser")
        assertFalse(viewModel.isButtonEnabled.value)
    }

    @Test
    fun `button is disabled when only password is entered`() {
        viewModel.onPasswordChange("password")
        assertFalse(viewModel.isButtonEnabled.value)
    }

    @Test
    fun `button is enabled when both username and password are filled`() {
        viewModel.onUsernameChange("testUser")
        viewModel.onPasswordChange("password")
        assertTrue(viewModel.isButtonEnabled.value)
    }
}