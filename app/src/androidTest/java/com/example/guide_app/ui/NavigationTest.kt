package com.example.guide_app.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.guide_app.screens.AppScreens
import com.example.guide_app.screens.HomeScreen
import com.example.guide_app.screens.PlaceDetailScreen
import com.example.guide_app.utils.PlaceType
import com.example.guide_app.viewModels.PlacesViewModel
import org.junit.Rule
import org.junit.Test

class NavigationTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun test_navigation_to_place_detail_with_parameters() {
        val placeId = 1
        val placeType = PlaceType.ATTRACTION.name

        composeTestRule.setContent {
            val navController = rememberNavController()
            val placesViewModel: PlacesViewModel = viewModel()

            // Створення навігаційного графа для тесту
            NavHost(navController = navController, startDestination = AppScreens.HomeScreen.route) {
                composable(AppScreens.HomeScreen.route) {
                    // Ваш HomeScreen, який містить кнопку для навігації
                    HomeScreen(navController, "testUser")
                }

                // Задаємо маршрут для PlaceDetailScreen
                composable(
                    route = "${AppScreens.PlaceDetailScreen.route}/{placeId}/{placeType}",
                    arguments = listOf(
                        navArgument("placeId") { type = NavType.IntType },
                        navArgument("placeType") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val placeId = backStackEntry.arguments?.getInt("placeId")
                    val placeTypeStr = backStackEntry.arguments?.getString("placeType")
                    val placeType = PlaceType.valueOf(placeTypeStr ?: PlaceType.ATTRACTION.name)
                    val place = placeId?.let { placesViewModel.getPlaceById(it, placeType) }

                    // PlaceDetailScreen для тесту
                    if (place != null) {
                        PlaceDetailScreen(navController, place)
                    }
                }
            }

            // Навігація до PlaceDetailScreen з параметрами
            navController.navigate("${AppScreens.PlaceDetailScreen.route}/$placeId/$placeType")
        }

        // Перевіряємо, чи відображається елемент на PlaceDetailScreen
        composeTestRule.onNodeWithTag("PlaceDetailScreenElement").assertIsDisplayed()
    }
}
