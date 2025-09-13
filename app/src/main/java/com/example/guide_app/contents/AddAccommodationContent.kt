package com.example.guide_app.contents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.entities.Place
import com.example.guide_app.utils.PlaceType
import com.example.guide_app.viewModels.PlacesViewModel

@Composable
fun AddAccommodationContent(
    navController: NavController,
    placesViewModel: PlacesViewModel,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("1.0") }
    var ratingError by remember { mutableStateOf(false) }

    Column(modifier = modifier
        .fillMaxWidth()
        .fillMaxHeight()
        .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,) {
        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text(stringResource(R.string.add_title)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = description,
            onValueChange = { description = it },
            label = { Text(stringResource(R.string.add_description)) },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 4
        )
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = imageUrl,
            onValueChange = { imageUrl = it },
            label = { Text(stringResource(R.string.add_imageUrl)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = rating,
            onValueChange = {
                rating = it
                ratingError = it.toFloatOrNull()?.let { r -> r < 0f || r > 5f } ?: true
            },
            label = { Text(stringResource(R.string.add_rating)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = ratingError
        )
        if (ratingError) {
            Text(
                text = stringResource(R.string.add_ratingError),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (!ratingError) {
                    val place = Place(
                        id = 0,
                        title = title.trim(),
                        description = description.trim(),
                        imageUrl = imageUrl.trim(),
                        typeId = PlaceType.ACCOMMODATION.id,
                        averageRating = rating.toFloat()
                    )
                    placesViewModel.addPlace(place, PlaceType.ACCOMMODATION)
                    navController.popBackStack()
                }
            },
            enabled = title.isNotBlank() && !ratingError,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(stringResource(R.string.add_accommodation))
        }
    }
}