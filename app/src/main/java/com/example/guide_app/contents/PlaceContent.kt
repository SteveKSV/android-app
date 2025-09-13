package com.example.guide_app.contents

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.guide_app.entities.Place
import com.example.guide_app.components.PlacesListScreen
import com.example.guide_app.R
@Composable
fun PlaceContent(
    modifier: Modifier = Modifier,
    places: List<Place>,
    onDelete: (Place) -> Unit,
    onItemClick: (Place) -> Unit,
    onAddClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        PlacesListScreen(
            places = places,
            onDelete = onDelete,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            onItemClick = onItemClick
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = onAddClick,
                modifier = Modifier.wrapContentHeight()
            ) {
                Text(stringResource(R.string.add_place))
            }
        }
    }
}
