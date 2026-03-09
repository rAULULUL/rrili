package com.example.callendar.data

// Sector data matching iOS version
val sectors = listOf(
    Sector(
        id = 1,
        name = "Digital",
        colorHex = "#4285F4",
        imageString = "digital"
    ),
    Sector(
        id = 2,
        name = "Social",
        colorHex = "#EA4335",
        imageString = "social"
    ),
    Sector(
        id = 3,
        name = "Ads",
        colorHex = "#FBBC05",
        imageString = "ads"
    ),
    Sector(
        id = 4,
        name = "Game",
        colorHex = "#34A853",
        imageString = "game"
    ),
    Sector(
        id = 5,
        name = "Fintech",
        colorHex = "#9C27B0",
        imageString = "fintech"
    )
)

// Company data for each sector
val Sector.coverCompany: List<Company>
    get() = when (this.id) {
        1 -> listOf(
            Company("GOOGL", "Alphabet", 1, 1),
            Company("MSFT", "Microsoft", 1, 1),
            Company("AAPL", "Apple", 1, 1)
        )
        2 -> listOf(
            Company("META", "Meta", 2, 1),
            Company("SNAP", "Snap", 2, 2),
            Company("PINS", "Pinterest", 2, 2)
        )
        3 -> listOf(
            Company("TTD", "Trade Desk", 3, 2),
            Company("CRTO", "Criteo", 3, 3)
        )
        4 -> listOf(
            Company("NTES", "NetEase", 4, 2),
            Company("TCOM", "Trip.com", 4, 2),
            Company("BILI", "Bilibili", 4, 3)
        )
        5 -> listOf(
            Company("V", "Visa", 5, 1),
            Company("MA", "Mastercard", 5, 1),
            Company("PYPL", "PayPal", 5, 2)
        )
        else -> emptyList()
    }