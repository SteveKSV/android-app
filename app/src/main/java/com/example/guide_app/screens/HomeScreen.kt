package com.example.guide_app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material3.Scaffold
import androidx.compose.ui.platform.testTag
import com.example.guide_app.components.BottomBarNavigation
import com.example.guide_app.components.SideNavigationRail
import com.example.guide_app.components.TopBar
import com.example.guide_app.contents.HomeContent
import com.example.guide_app.utils.ScreenType
import com.example.guide_app.utils.getScreenType

@Composable
fun HomeScreen(navController: NavController, username: String) {
    val screenType = getScreenType()

    when (screenType) {
        ScreenType.COMPACT -> {
            Scaffold(
                topBar = {
                    TopBar(title = "Home", navController = navController)
                },
                bottomBar = {
                    BottomBarNavigation(navController)
                },
                containerColor = MaterialTheme.colorScheme.background,
            ) { innerPadding ->
                HomeContent(
                    navController = navController,
                    username = username,
                    modifier = Modifier
                        .padding(innerPadding)
                        .testTag("HomeScreenElement")
                )
            }
        }

        else -> {
            Scaffold(
                topBar = { TopBar(title = "Home", navController = navController) },
                containerColor = MaterialTheme.colorScheme.background,
            ) { innerPadding ->
                Row(modifier = Modifier.fillMaxSize()) {
                    SideNavigationRail(navController = navController) {
                        HomeContent(
                            navController = navController,
                            username = username,
                            modifier = Modifier
                                .padding(innerPadding)
                                .padding(16.dp)
                                .testTag("HomeScreenElement")
                        )
                    }
                }
            }
        }
    }
}
