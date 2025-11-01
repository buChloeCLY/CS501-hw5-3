package com.example.tour.data

// Destination categories
enum class DestinationCategory(val displayName: String) {
    MUSEUMS("Museums"),
    PARKS("Parks"),
    RESTAURANTS("Restaurants"),
    MARKETS("Markets")
}

data class Location(
    val id: Int,
    val name: String,
    val description: String,
    val category: DestinationCategory
)