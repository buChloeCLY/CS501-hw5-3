package com.example.tour.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tour.components.TourTopAppBar
import com.example.tour.viewmodels.TourViewModel


@Composable
fun DetailScreen(
    locationId: Int, // Int argument passed from navigation
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val viewModel: TourViewModel = viewModel()
    val location = viewModel.getLocationById(locationId)

    Scaffold(
        topBar = {
            TourTopAppBar(
                title = location?.name ?: "Details",
                showBackButton = true,
                showHomeButton = true, // Home button available in detail screen
                onBackClick = onBackClick,
                onHomeClick = onHomeClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (location != null) {
                Text(
                    text = location.name,
                    style = MaterialTheme.typography.displaySmall,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = location.description,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Justify
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Category: ${location.category.displayName}",
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = "ID: ${location.id}",
                    style = MaterialTheme.typography.bodySmall
                )
            } else {
                Text(
                    text = "Location not found",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onHomeClick
            ) {
                Text(text = "Go Home")
            }
        }
    }
}