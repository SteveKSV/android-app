package com.example.guide_app.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.navigation.NavController
import com.example.guide_app.screens.AppScreens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    title: String,
    navController: NavController,
    canNavigateBack: Boolean =
        navController.previousBackStackEntry != null &&
                navController.currentDestination?.route != AppScreens.HomeScreen.route
) {
    val navIcon: (@Composable () -> Unit)? = if (canNavigateBack) {
        {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Назад"
                )
            }
        }
    } else {
        null
    }

    if (navIcon != null) {
        TopAppBar(
            modifier = Modifier.testTag("TopBar"),
            title = { Text(text = title) },
            navigationIcon = navIcon,
        )
    }
}
