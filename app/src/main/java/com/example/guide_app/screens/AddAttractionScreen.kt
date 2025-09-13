package com.example.guide_app.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.components.BottomBarNavigation
import com.example.guide_app.components.SideNavigationRail
import com.example.guide_app.components.TopBar
import com.example.guide_app.contents.AddAttractionContent
import com.example.guide_app.contents.AddRestaurantContent
import com.example.guide_app.utils.ScreenType
import com.example.guide_app.utils.getScreenType
import com.example.guide_app.viewModels.PlacesViewModel

@Composable
fun AddAttractionScreen(
    navController: NavController,
    placesViewModel: PlacesViewModel
) {
    val screenType = getScreenType() // Визначаємо тип екрану (COMPACT чи інший)

    when (screenType) {
        ScreenType.COMPACT -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.add_attraction), navController = navController) },
                bottomBar = { BottomBarNavigation(navController) },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                AddAttractionContent(
                    navController = navController,
                    placesViewModel = placesViewModel,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        else -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.add_attraction), navController = navController) },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                Row(modifier = Modifier.fillMaxSize()) {
                    SideNavigationRail(navController = navController) {
                        AddAttractionContent(
                            navController = navController,
                            placesViewModel = placesViewModel,
                            modifier = Modifier
                                .padding(innerPadding)
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}