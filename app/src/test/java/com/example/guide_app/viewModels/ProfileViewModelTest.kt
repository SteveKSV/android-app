package com.example.guide_app.viewModels

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class ProfileViewModelTest {
    private lateinit var viewModel: ProfileViewModel

    @Before
    fun setup() {
        viewModel = ProfileViewModel()
    }

    @Test
    fun `username should update correctly`() {
        viewModel.updateUsername("newuser")
        assertEquals("newuser", viewModel.username.value)
    }
}
