package com.example.guide_app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.components.BottomBarNavigation
import com.example.guide_app.contents.ProfileContent
import com.example.guide_app.components.TopBar
import com.example.guide_app.components.SideNavigationRail
import com.example.guide_app.utils.ScreenType
import com.example.guide_app.utils.getScreenType
import com.example.guide_app.viewModels.ProfileViewModel

@Composable
fun ProfileScreen(username: String, navController: NavController, profileViewModel: ProfileViewModel) {
    val screenType = getScreenType()

    when (screenType) {
        ScreenType.COMPACT -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.profile), navController = navController) },
                bottomBar = { BottomBarNavigation(navController) },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                ProfileContent(
                    username = username,
                    profileViewModel = profileViewModel,
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp),
                    navController = navController
                )
            }
        }
        else -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.profile), navController = navController) },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = innerPadding.calculateTopPadding(),
                            start = innerPadding.calculateStartPadding(LayoutDirection.Ltr),
                            end = innerPadding.calculateEndPadding(LayoutDirection.Ltr)
                            // знизу падінгу немає
                        )
                ) {
                    SideNavigationRail(navController = navController) {
                        ProfileContent(
                            username = username,
                            profileViewModel = profileViewModel,
                            modifier = Modifier.padding(16.dp),
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}
