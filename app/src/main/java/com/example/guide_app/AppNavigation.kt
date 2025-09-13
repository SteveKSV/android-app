package com.example.guide_app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.guide_app.data.PlaceDao
import com.example.guide_app.repositories.PlacesRepository
import com.example.guide_app.screens.AppScreens
import com.example.guide_app.screens.HomeScreen
import com.example.guide_app.screens.AttractionsScreen
import com.example.guide_app.screens.AccommodationsScreen
import com.example.guide_app.screens.AddAccommodationScreen
import com.example.guide_app.screens.AddAttractionScreen
import com.example.guide_app.screens.AddRestaurantScreen
import com.example.guide_app.screens.LoginScreen
import com.example.guide_app.screens.PlaceDetailScreen
import com.example.guide_app.screens.ProfileScreen
import com.example.guide_app.screens.RegisterScreen
import com.example.guide_app.screens.RestaurantsScreen
import com.example.guide_app.screens.SettingsScreen
import com.example.guide_app.utils.PlaceType
import com.example.guide_app.viewModels.PlacesViewModel
import com.example.guide_app.viewModels.PlacesViewModelFactory
import com.example.guide_app.viewModels.ProfileViewModel

/*
* Створення контролеру навігації для переходу між екранами
*/

@Composable
fun AppNavigation(
    profileViewModel: ProfileViewModel = viewModel(),
    placesViewModel: PlacesViewModel
) {
    val navController = rememberNavController()
    val username = profileViewModel.username.value

    NavHost(navController = navController, startDestination = AppScreens.LoginScreen.route) {
        composable(AppScreens.LoginScreen.route) {
            LoginScreen(navController, profileViewModel)
        }
        composable(AppScreens.RegisterScreen.route) {
            RegisterScreen(navController)
        }
        composable(AppScreens.HomeScreen.route) {
            HomeScreen(navController, username)
        }
        composable(AppScreens.SettingsScreen.route) {
            SettingsScreen(navController)
        }
        composable(AppScreens.AccommodationsScreen.route) {
            AccommodationsScreen(navController, placesViewModel)
        }
        composable(AppScreens.AttractionsScreen.route) {
            AttractionsScreen(navController, placesViewModel)
        }
        composable(AppScreens.RestaurantsScreen.route) {
            RestaurantsScreen(navController, placesViewModel)
        }
        composable(AppScreens.ProfileScreen.route) {
            ProfileScreen(username, navController, profileViewModel)
        }
        composable(
            route = "${AppScreens.PlaceDetailScreen.route}/{placeId}",
            arguments = listOf(
                navArgument("placeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId")

            placeId?.let {
                placesViewModel.getPlaceById(it)
            }

            val place by placesViewModel.selectedPlace.collectAsState()

            place?.let {
                PlaceDetailScreen(navController, it)
            }
        }
        composable(AppScreens.AddAttractionScreen.route) {
            AddAttractionScreen(navController, placesViewModel)
        }
        composable(AppScreens.AddAccommodationScreen.route) {
            AddAccommodationScreen(navController, placesViewModel)
        }
        composable(AppScreens.AddRestaurantScreen.route) {
            AddRestaurantScreen(navController, placesViewModel)
        }
    }
}
