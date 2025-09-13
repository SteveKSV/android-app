package com.example.guide_app.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.guide_app.screens.LoginScreen
import com.example.guide_app.viewModels.ProfileViewModel
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_displaysFields_and_allowsLogin() {
        composeTestRule.setContent {
            val navController: NavHostController = rememberNavController()
            val profileViewModel = ProfileViewModel()
            LoginScreen(navController = navController, profileViewModel = profileViewModel)
        }

        // Перевірка наявності полів
        composeTestRule.onNodeWithTag("UsernameField").assertExists()
        composeTestRule.onNodeWithTag("PasswordField").assertExists()

        // Перевірка, що кнопка спочатку не активна
        composeTestRule.onNodeWithTag("LoginButton").assertIsNotEnabled()

        // Введення валідних даних
        composeTestRule.onNodeWithTag("UsernameField").performTextInput("testuser")
        composeTestRule.onNodeWithTag("PasswordField").performTextInput("password123")

        // Перевірка, що кнопка стала активною
        composeTestRule.onNodeWithTag("LoginButton").assertIsEnabled()
    }
}
