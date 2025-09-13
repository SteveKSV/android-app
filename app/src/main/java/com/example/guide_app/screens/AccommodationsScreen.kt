package com.example.guide_app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.components.BottomBarNavigation
import com.example.guide_app.components.SideNavigationRail
import com.example.guide_app.components.TopBar
import com.example.guide_app.contents.PlaceContent
import com.example.guide_app.contents.PlaceDetailContent
import com.example.guide_app.entities.Place
import com.example.guide_app.utils.PlaceType
import com.example.guide_app.utils.ScreenType
import com.example.guide_app.utils.getScreenType
import com.example.guide_app.viewModels.PlacesViewModel

@Composable
fun AccommodationsScreen(navController: NavController, placesViewModel: PlacesViewModel = viewModel()) {
    val screenType = getScreenType()
    val places by placesViewModel.places.collectAsState()
    val selectedPlace = remember { mutableStateOf<Place?>(null) }

    LaunchedEffect(Unit) {
        placesViewModel.getPlaces(PlaceType.ACCOMMODATION)
    }

    when (screenType) {
        ScreenType.COMPACT -> {
            Scaffold(
                topBar = {
                    TopBar(
                        title = stringResource(R.string.accommodation_topBar),
                        navController = navController
                    )
                },
                bottomBar = {
                    BottomBarNavigation(navController)
                }
            ) { innerPadding ->
                PlaceContent(
                    places = places,
                    onDelete = { placesViewModel.deletePlace(it.id, PlaceType.ACCOMMODATION) },
                    onItemClick = { navController.navigate("${AppScreens.PlaceDetailScreen.route}/${it.id}") },
                    modifier = Modifier.padding(innerPadding),
                    onAddClick = { navController.navigate(AppScreens.AddAccommodationScreen.route) }
                )
            }
        }
        else -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.accommodation_topBar), navController = navController) }
            ) { innerPadding ->
                Row(modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                ) {
                    SideNavigationRail(navController) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            PlaceContent(
                                places = places,
                                onDelete = { placesViewModel.deletePlace(it.id, PlaceType.ACCOMMODATION) },
                                onItemClick = { place ->
                                    selectedPlace.value = place
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                onAddClick = { navController.navigate(AppScreens.AddAccommodationScreen.route) }
                            )

                            // Show details of the selected place
                            selectedPlace.value?.let { place ->
                                PlaceDetailContent(
                                    place = place,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
