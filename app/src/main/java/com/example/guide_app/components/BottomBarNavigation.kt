package com.example.guide_app.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.guide_app.R
import com.example.guide_app.screens.AppScreens

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

@Composable
fun BottomBarNavigation(navController: NavController) {
    val items = listOf(
        BottomNavItem(stringResource(R.string.home), Icons.Default.Home, AppScreens.HomeScreen.route),
        BottomNavItem(stringResource(R.string.profile), Icons.Default.Person, AppScreens.ProfileScreen.route)
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState()

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = navBackStackEntry.value?.destination?.route == item.route,
                onClick = {
                    if (navController.currentDestination?.route != item.route) {
                        navController.navigate(item.route)
                    }
                }
            )
        }
    }
}


