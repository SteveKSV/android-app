package com.example.guide_app.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.example.guide_app.entities.Place
import com.example.guide_app.utils.ScreenType
import com.example.guide_app.utils.getScreenType
import kotlin.text.*


@Composable
fun PlacesListScreen(
    places: List<Place>,
    onDelete: (Place) -> Unit,
    onItemClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 25.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        items(places) { place ->
            PlaceListItem(
                place = place,
                onDelete = onDelete,
                modifier = Modifier
                    .fillMaxWidth(),
                onItemClick = onItemClick
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PlaceListItem(
    place: Place,
    onDelete: (Place) -> Unit,
    onItemClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    val screenType = getScreenType()

    val titleFontSize = when (screenType) {
        ScreenType.COMPACT -> MaterialTheme.typography.headlineSmall.fontSize * 0.8f
        ScreenType.MEDIUM -> MaterialTheme.typography.headlineSmall.fontSize
        ScreenType.EXPANDED -> MaterialTheme.typography.headlineSmall.fontSize * 1.2f
    }

    val descriptionFontSize = when (screenType) {
        ScreenType.COMPACT -> MaterialTheme.typography.bodyMedium.fontSize * 0.9f
        ScreenType.MEDIUM -> MaterialTheme.typography.bodyMedium.fontSize
        ScreenType.EXPANDED -> MaterialTheme.typography.bodyMedium.fontSize * 1.1f
    }

    Card(
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
            .testTag("Card")
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onItemClick(place) }
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.Top
            ) {
                val painter = rememberAsyncImagePainter(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(place.imageUrl)
                        .crossfade(true)
                        .build()
                )

                Image(
                    painter = painter,
                    contentDescription = place.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(8.dp))
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Text(
                            text = place.title,
                            fontSize = titleFontSize,
                            fontWeight = MaterialTheme.typography.headlineSmall.fontWeight,
                            color = Color(0xFF840EA4),
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { onDelete(place) },
                            modifier = Modifier
                                .size(24.dp)
                                .padding(start = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Delete",
                                tint = Color.Red
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = place.description,
                        fontSize = descriptionFontSize,
                        fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                        color = Color.Black,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RatingStars(rating = place.averageRating)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = place.averageRating.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}





