package com.example.guide_app.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.components.TopBar
import com.example.guide_app.contents.PlaceDetailContent
import com.example.guide_app.entities.Place

@Composable
fun PlaceDetailScreen(navController: NavController, place: Place) {
    Scaffold(
        topBar = { TopBar(title = stringResource(R.string.details), navController = navController) }
    ) { innerPadding ->
        PlaceDetailContent(
            place = place,
            modifier = Modifier.testTag("PlaceDetailScreenElement").padding(innerPadding),

        )
    }
}
