package com.example.guide_app.contents

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.guide_app.AboutActivity
import com.example.guide_app.R
import com.example.guide_app.screens.AppScreens
import androidx.compose.ui.platform.LocalContext
import com.example.guide_app.PlaceListActivity


@Composable
fun HomeContent(navController: NavController, username: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.helloMessage, username), style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(24.dp))
        MenuCard(stringResource(R.string.attraction_card)) { navController.navigate(AppScreens.AttractionsScreen.route) }
        Spacer(modifier = Modifier.height(16.dp))
        MenuCard(stringResource(R.string.accommodation_card)) { navController.navigate(AppScreens.AccommodationsScreen.route) }
        Spacer(modifier = Modifier.height(16.dp))
        MenuCard(stringResource(R.string.restaurant_card)) { navController.navigate(AppScreens.RestaurantsScreen.route) }

        Button(onClick = {
            val intent = Intent(context, AboutActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) // додай цей прапор
            context.startActivity(intent)
        }) {
            Text(stringResource(R.string.about_button))
        }

        Button(onClick = {
            val intent = Intent(context, PlaceListActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }) {
            Text(stringResource(R.string.list_places))
        }
    }
}

@Composable
fun MenuCard(title: String, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEADD97)),
        border = BorderStroke(2.dp, Color.Black),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            SelectionContainer {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFF840EA4),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}