package com.example.guide_app.screens

// Список констант
sealed class AppScreens(val route: String) {
    object LoginScreen : AppScreens("LoginScreen")
    object RegisterScreen : AppScreens("RegisterScreen")
    object HomeScreen : AppScreens("HomeScreen")
    object AttractionsScreen : AppScreens("AttractionsScreen")
    object AccommodationsScreen : AppScreens("AccommodationsScreen")
    object RestaurantsScreen : AppScreens("RestaurantsScreen")
    object ProfileScreen : AppScreens("ProfileScreen")
    object PlaceDetailScreen : AppScreens("PlaceDetailScreen")
    object AddAccommodationScreen : AppScreens("AddAccommodationScreen")
    object AddAttractionScreen : AppScreens("AddAttractionScreen")
    object AddRestaurantScreen : AppScreens("AddRestaurantScreen")
    object SettingsScreen : AppScreens("SettingsScreen")
}
