package com.kasthkala.app.data.model

data class WoodType(
    val id: Int,
    val nameEn: String,
    val nameKn: String,
    val pricePerSqFt: Float,     // INR per sq ft
    val weightPerSheet: Float,    // kg per 4x8 sheet
    val description: String
)

object WoodTypes {
    val all = listOf(
        WoodType(1, "Teak (Sagwan)", "ತೇಗ (ಸಾಗವಾನ್)", 280f, 32f,
            "Premium hardwood. Highly durable, termite-resistant, excellent finish."),
        WoodType(2, "Sheesham (Rosewood)", "ಶೀಶಮ್ (ರೋಸ್‌ವುಡ್)", 200f, 28f,
            "Strong grain patterns. Good for furniture & decorative work."),
        WoodType(3, "Pine Wood", "ಪೈನ್ ಮರ", 90f, 18f,
            "Lightweight, affordable. Good for bedroom furniture & shelves."),
        WoodType(4, "Plywood (BWR)", "ಪ್ಲೈವುಡ್ (BWR)", 65f, 22f,
            "Boiling Water Resistant. Widely used for cabinets & wardrobes."),
        WoodType(5, "MDF Board", "MDF ಬೋರ್ಡ್", 55f, 25f,
            "Smooth surface. Ideal for painted furniture & modular units."),
        WoodType(6, "Neem Wood", "ಬೇವಿನ ಮರ", 110f, 20f,
            "Naturally pest-resistant. Great for kitchen & storage furniture.")
    )
}
