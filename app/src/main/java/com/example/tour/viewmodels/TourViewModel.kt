package com.example.tour.viewmodels

import androidx.lifecycle.ViewModel
import com.example.tour.data.DestinationCategory
import com.example.tour.data.Data

// Manage tour data and logic
class TourViewModel : ViewModel() {
    fun getCategories(): List<DestinationCategory> {
        return DestinationCategory.values().toList()
    }

    fun getLocationsByCategory(category: String): List<com.example.tour.data.Location> {
        return Data.getLocationsByCategory(category)
    }

    fun getLocationById(id: Int): com.example.tour.data.Location? {
        return Data.getLocationById(id)
    }

    fun getCategoryDisplayName(categoryName: String): String {
        return DestinationCategory.values()
            .find { it.name == categoryName }
            ?.displayName ?: categoryName
    }
}