package com.example.guide_app.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.guide_app.R
import com.example.guide_app.screens.AppScreens

data class SideNavItem(val label: String, val icon: ImageVector, val route: String)

@Composable
fun SideNavigationRail(
    navController: NavController,
    content: @Composable () -> Unit
) {
    val items = listOf(
        SideNavItem(stringResource(R.string.home), Icons.Default.Home, AppScreens.HomeScreen.route),
        SideNavItem(stringResource(R.string.profile), Icons.Default.Person, AppScreens.ProfileScreen.route)
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState()

    Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail(
            modifier = Modifier.testTag("NavigationRail").fillMaxHeight(),
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items.forEach { item ->
                    NavigationRailItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = navBackStackEntry.value?.destination?.route?.startsWith(item.route) == true,
                        onClick = {
                            if (navController.currentDestination?.route != item.route) {
                                navController.navigate(item.route)
                            }

                        }
                    )
                }
            }
        }

        Surface(modifier = Modifier.weight(1f)) {
            content()
        }
    }
}
