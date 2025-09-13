package com.example.guide_app.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavController
import com.example.guide_app.viewModels.LoginViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.guide_app.R
import com.example.guide_app.viewModels.ProfileViewModel

@Composable
fun LoginScreen(navController: NavController, profileViewModel: ProfileViewModel) {
    val loginViewModel: LoginViewModel = viewModel()

    Column(modifier = Modifier.padding(top = 35.dp).fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(
            text = stringResource(R.string.login_message_button),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        TextField(
            value = loginViewModel.user.value.username,
            onValueChange = { loginViewModel.onUsernameChange(it) },
            label = { Text(stringResource(R.string.username)) },
            modifier = Modifier.testTag("UsernameField")
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = loginViewModel.user.value.password,
            onValueChange = { loginViewModel.onPasswordChange(it) },
            label = { Text(stringResource(R.string.password)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.testTag("PasswordField")
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                Log.d("Login", "User: ${loginViewModel.user.value}")

                loginViewModel.loginUser(
                    onSuccess = { token ->
                        profileViewModel.updateUsername(loginViewModel.user.value.username)
                        navController.navigate(AppScreens.HomeScreen.route) {
                            popUpTo(AppScreens.LoginScreen.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onError = { errorMsg ->
                        Log.e("Login", errorMsg)
                        loginViewModel.errorMessage.value = errorMsg
                    }
                )
            },
            enabled = loginViewModel.isButtonEnabled.value,
            modifier = Modifier.testTag("LoginButton")
        ) {
            Text(stringResource(R.string.login_message_button))
        }
        if (loginViewModel.isLoading.value) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
        }

        Spacer(modifier = Modifier.height(8.dp))
        loginViewModel.errorMessage.value?.let { error ->
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
        TextButton(
            onClick = { navController.navigate(AppScreens.RegisterScreen.route)},
            modifier = Modifier.testTag("LoginButton")
        ) {
            Text(stringResource(R.string.loginRegister_message))
        }

    }
}
