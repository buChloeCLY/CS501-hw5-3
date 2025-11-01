package com.example.tour.data

object Data {
    val locations = listOf(
        Location(
            id = 1,
            name = "MIT Museum",
            description = "More than one million objects depict the wide interests of the MIT community from its founding in 1861 to today's cutting-edge current research.",
            category = DestinationCategory.MUSEUMS
        ),
        Location(
            id = 2,
            name = "Museum of Fine Arts",
            description = "Showcasing ancient artistry and modern masterpieces, local legends and global visionaries, our renowned collection of nearly 500,000 works tells the story of the human experience—a story that holds unique meaning for everyone.",
            category = DestinationCategory.MUSEUMS
        ),
        Location(
            id = 3,
            name = "Fenway Park",
            description = "Since 1912, fans have flocked to Fenway Park to watch the home team play in the heart of Boston. It is referred to as, America's Most Beloved Ballpark by Major League Baseball and sports enthusiasts.",
            category = DestinationCategory.PARKS
        ),
        Location(
            id = 4,
            name = "Boston Common",
            description = "Established in 1634, Boston Common is America’s oldest public park. Hear the echoes of 350 years of the most extraordinary history of America's oldest park.",
            category = DestinationCategory.PARKS
        ),
        Location(
            id = 5,
            name = "Grill 23 & Bar",
            description = "Brandt family beef, New England seafood, seasonal produce, decadent desserts, a world-class wine list, outstanding service and warm hospitality. A truly American experience. ",
            category = DestinationCategory.RESTAURANTS
        ),
        Location(
            id = 6,
            name = "Quincy Market",
            description = "Over 80 businesses occupy Boston’s iconic mixed use festival marketplace. Customers enjoy unique, locally loved, and nationally recognized shops while indulging in the worldwide cuisine at our restaurants, pubs, and in the world-famous Quincy Market Colonnade.",
            category = DestinationCategory.MARKETS
        )
    )

    fun getLocationsByCategory(category: String): List<Location> {
        return locations.filter { it.category.name == category }
    }

    fun getLocationById(id: Int): Location? {
        return locations.find { it.id == id }
    }
}