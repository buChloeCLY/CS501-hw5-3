package com.example.tour.navigation


object Routes {
    // Main screen routes
    const val HOME = "home"                           // Home screen route
    const val CATEGORIES = "categories"               // Categories screen route
    const val LIST = "list/{category}"               // List screen with String argument
    const val DETAIL = "detail/{locationId}"         // Detail screen with Int argument

    // Parameter keys for type-safe navigation
    const val CATEGORY_PARAM = "category"            // String parameter key for category
    const val LOCATION_ID_PARAM = "locationId"       // Int parameter key for location ID

    // Route builders for type-safe navigation
    fun buildListRoute(category: String): String = "list/$category"
    fun buildDetailRoute(locationId: Int): String = "detail/$locationId"
}