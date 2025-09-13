package com.example.guide_app.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.viewModels.RegisterViewModel

@Composable
fun RegisterScreen(navController: NavController) {
    val registerViewModel: RegisterViewModel = viewModel()
    val fieldModifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp)
        .widthIn(max = 500.dp)

    Column(modifier = Modifier.padding(top = 35.dp).fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(
            text = stringResource(R.string.register_message_button),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        TextField(
            value = registerViewModel.user.value.username,
            onValueChange = { registerViewModel.onUsernameChange(it) },
            label = { Text(stringResource(R.string.username)) },
            modifier = fieldModifier
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = registerViewModel.user.value.password,
            onValueChange = { registerViewModel.onPasswordChange(it) },
            label = { Text(stringResource(R.string.password)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            modifier = fieldModifier
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = registerViewModel.user.value.birthDate.orEmpty(),
            onValueChange = { registerViewModel.onBirthDateChange(it) },
            label = { Text(stringResource(R.string.birthDate)) },
            isError = !registerViewModel.isBirthDateValid.value,
            modifier = fieldModifier
        )

        if (!registerViewModel.isBirthDateValid.value) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 4.dp)
            ) {
                Text(
                    text = stringResource(R.string.error_birthDate),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }


        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 55.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = registerViewModel.user.value.acceptedPrivacyPolicy,
                onCheckedChange = { registerViewModel.onPrivacyPolicyChange(it) }
            )
            Text(stringResource(R.string.privacy_policy))
        }
        Spacer(modifier = Modifier.height(8.dp))
        registerViewModel.errorMessage.value?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        TextButton(onClick = { navController.navigate(AppScreens.LoginScreen.route) }) {
            Text(stringResource(R.string.registerLogin_message))
        }
        Button(
            onClick = {
                registerViewModel.registerUser(
                    onSuccess = {
                        Log.d("Register", "User: ${registerViewModel.user.value}")
                        navController.navigate(AppScreens.LoginScreen.route)
                    },
                    onError = { errorMsg ->
                        Log.e("Register", errorMsg)
                        registerViewModel.errorMessage.value = errorMsg
                    }
                )
            },
            enabled = registerViewModel.isButtonEnabled.value
        ) {
            Text(stringResource(R.string.register_message_button))
        }
        if (registerViewModel.isLoading.value) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
        }
    }
}