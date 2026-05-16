package com.kasthkala.app.data.model

enum class FurnitureCategory(val displayNameEn: String, val displayNameKn: String, val emoji: String) {
    ALL("All", "ಎಲ್ಲಾ", "🪑"),
    SOFA("Sofas", "ಸೋಫಾಗಳು", "🛋️"),
    BED("Beds", "ಹಾಸಿಗೆಗಳು", "🛏️"),
    CABINET("Cabinets", "ಕ್ಯಾಬಿನೆಟ್‌ಗಳು", "🗄️"),
    TABLE("Tables", "ಮೇಜುಗಳು", "🍽️"),
    WARDROBE("Wardrobes", "ಬಟ್ಟೆ ಕೋಣೆ", "🚪")
}

data class FurnitureDesign(
    val id: Int,
    val nameEn: String,
    val nameKn: String,
    val category: FurnitureCategory,
    val imageUrl: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val styleTags: List<String>,
    val defaultLength: Float,
    val defaultWidth: Float,
    val defaultHeight: Float
)
