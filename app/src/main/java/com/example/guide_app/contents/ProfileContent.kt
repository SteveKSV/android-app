package com.example.guide_app.contents

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.screens.AppScreens
import com.example.guide_app.viewModels.ProfileViewModel

@Composable
fun ProfileContent(
    username: String,
    profileViewModel: ProfileViewModel,
    modifier: Modifier = Modifier,
    navController: NavController
) {
    val localUsername = remember { mutableStateOf(profileViewModel.username.value) }
    val isLoading = profileViewModel.isLoading.value
    val errorMessage = profileViewModel.errorMessage.value
    val successMessage = profileViewModel.successMessage.value

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .wrapContentWidth(Alignment.CenterHorizontally),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.profile_title, username),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            Text(stringResource(R.string.change_username), style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = localUsername.value,
                onValueChange = { localUsername.value = it },
                label = { Text(stringResource(R.string.new_username)) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                    unfocusedIndicatorColor = Color.Gray
                ),
                isError = localUsername.value.isEmpty(),
                supportingText = {
                    if (localUsername.value.isEmpty()) {
                        Text(stringResource(R.string.username_empty_error), color = MaterialTheme.colorScheme.error)
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    profileViewModel.updateUser(
                        newUsername = localUsername.value,
                        onSuccess = {
                            localUsername.value = profileViewModel.username.value
                        }
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = localUsername.value != username && localUsername.value.isNotEmpty()
            ) {
                Text(stringResource(R.string.update_username))
            }

            if (isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                CircularProgressIndicator()
            }

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            if (successMessage != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = successMessage,
                    color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onClick = { navController.navigate(AppScreens.SettingsScreen.route) }
            ) {
                Text(stringResource(R.string.go_to_settings))
            }
        }
    }
}
