package com.example.tour

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.tour.navigation.TourNavGraph
import com.example.tour.ui.theme.TourTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TourTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    Tour(navController = navController)
                }
            }
        }
    }
}


@Composable
fun Tour(navController: androidx.navigation.NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "root",
        modifier = Modifier.fillMaxSize()
    ) {
        TourNavGraph(navController)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TourTheme {
        val navController = rememberNavController()
        Tour(navController = navController)
    }
}