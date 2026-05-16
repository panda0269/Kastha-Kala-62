package com.kasthkala.app.data.repository

import com.kasthkala.app.data.model.FurnitureCategory
import com.kasthkala.app.data.model.FurnitureDesign

object DesignRepository {

    private val UNSPLASH_BASE = "https://images.unsplash.com"

    val designs = listOf(
        // ── SOFAS ──────────────────────────────────────────────────────────
        FurnitureDesign(
            id = 1, nameEn = "Royal Comfort Sofa", nameKn = "ರಾಯಲ್ ಕಂಫರ್ಟ್ ಸೋಫಾ",
            category = FurnitureCategory.SOFA,
            imageUrl = "$UNSPLASH_BASE/photo-1555041469-a586c61ea9bc?w=800&q=80",
            descriptionEn = "A luxurious 3-seater sofa with deep cushioning, wooden legs, and premium fabric upholstery. Perfect for living rooms.",
            descriptionKn = "ಆಳವಾದ ಕುಶನ್, ಮರದ ಕಾಲುಗಳು ಮತ್ತು ಉನ್ನತ ಮಟ್ಟದ ಬಟ್ಟೆ ಹೊದಿಕೆಯೊಂದಿಗೆ ಐಷಾರಾಮಿ 3-ಆಸನದ ಸೋಫಾ.",
            styleTags = listOf("Modern", "Luxury", "3-Seater"),
            defaultLength = 7f, defaultWidth = 3f, defaultHeight = 3f
        ),
        FurnitureDesign(
            id = 2, nameEn = "Minimal L-Shape Sofa", nameKn = "ಮಿನಿಮಲ್ L-ಆಕಾರದ ಸೋಫಾ",
            category = FurnitureCategory.SOFA,
            imageUrl = "$UNSPLASH_BASE/photo-1493663284031-b7e3aefcae8e?w=800&q=80",
            descriptionEn = "Contemporary L-shaped sectional sofa. Clean lines with beige fabric, ideal for modern apartments.",
            descriptionKn = "ಆಧುನಿಕ L-ಆಕಾರದ ಸೋಫಾ. ಬೇಜ್ ಬಟ್ಟೆಯೊಂದಿಗೆ ಸ್ವಚ್ಛ ರೇಖೆಗಳು.",
            styleTags = listOf("Contemporary", "L-Shape", "Minimalist"),
            defaultLength = 9f, defaultWidth = 6f, defaultHeight = 3f
        ),
        FurnitureDesign(
            id = 3, nameEn = "Classic Wooden Sofa", nameKn = "ಕ್ಲಾಸಿಕ್ ಮರದ ಸೋಫಾ",
            category = FurnitureCategory.SOFA,
            imageUrl = "$UNSPLASH_BASE/photo-1631679706909-1844bbd07221?w=800&q=80",
            descriptionEn = "Traditional sofa set with ornate wooden frame, thick cushions. Great for Indian-style drawing rooms.",
            descriptionKn = "ಅಲಂಕೃತ ಮರದ ಚೌಕಟ್ಟು, ದಪ್ಪ ಕುಶನ್‌ಗಳೊಂದಿಗೆ ಸಾಂಪ್ರದಾಯಿಕ ಸೋಫಾ ಸೆಟ್.",
            styleTags = listOf("Classic", "Wooden", "Traditional"),
            defaultLength = 6f, defaultWidth = 2.5f, defaultHeight = 3.5f
        ),
        FurnitureDesign(
            id = 4, nameEn = "Studio Compact Sofa", nameKn = "ಸ್ಟುಡಿಯೋ ಕಾಂಪ್ಯಾಕ್ಟ್ ಸೋಫಾ",
            category = FurnitureCategory.SOFA,
            imageUrl = "$UNSPLASH_BASE/photo-1550254478-ead40cc54513?w=800&q=80",
            descriptionEn = "Compact 2-seater loveseat sofa. Space-saving design with bold color options for studio apartments.",
            descriptionKn = "ಕಾಂಪ್ಯಾಕ್ಟ್ 2-ಆಸನದ ಸೋಫಾ. ಸ್ಟುಡಿಯೋ ಅಪಾರ್ಟ್‌ಮೆಂಟ್‌ಗಳಿಗೆ ಸ್ಥಳ-ಉಳಿತಾಯ ವಿನ್ಯಾಸ.",
            styleTags = listOf("Compact", "Bold Colors", "2-Seater"),
            defaultLength = 5f, defaultWidth = 2.5f, defaultHeight = 3f
        ),

        // ── BEDS ───────────────────────────────────────────────────────────
        FurnitureDesign(
            id = 5, nameEn = "King Platform Bed", nameKn = "ಕಿಂಗ್ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ ಮಂಚ",
            category = FurnitureCategory.BED,
            imageUrl = "$UNSPLASH_BASE/photo-1505693314120-0d443867891c?w=800&q=80",
            descriptionEn = "King-size platform bed with tall upholstered headboard. Creates a hotel-suite feel in your bedroom.",
            descriptionKn = "ಎತ್ತರದ ತಲೆಹಾಸಿನೊಂದಿಗೆ ಕಿಂಗ್ ಸೈಜ್ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ ಮಂಚ.",
            styleTags = listOf("King Size", "Luxury", "Upholstered"),
            defaultLength = 7f, defaultWidth = 6.5f, defaultHeight = 4f
        ),
        FurnitureDesign(
            id = 6, nameEn = "Teak Storage Bed", nameKn = "ತೇಗದ ಸ್ಟೋರೇಜ್ ಮಂಚ",
            category = FurnitureCategory.BED,
            imageUrl = "$UNSPLASH_BASE/photo-1631049307264-da0ec9d70304?w=800&q=80",
            descriptionEn = "Double bed with hydraulic storage underneath. Solid teak wood frame with box storage mechanism.",
            descriptionKn = "ಕೆಳಗೆ ಹೈಡ್ರಾಲಿಕ್ ಸ್ಟೋರೇಜ್‌ನೊಂದಿಗೆ ಡಬಲ್ ಮಂಚ. ಗಟ್ಟಿಯಾದ ತೇಗದ ಮರದ ಚೌಕಟ್ಟು.",
            styleTags = listOf("Storage", "Teak", "Double"),
            defaultLength = 6.5f, defaultWidth = 5f, defaultHeight = 3.5f
        ),
        FurnitureDesign(
            id = 7, nameEn = "Bunk Bed with Study", nameKn = "ಅಧ್ಯಯನ ಕೋಣೆ ಸಹಿತ ಬಂಕ್ ಮಂಚ",
            category = FurnitureCategory.BED,
            imageUrl = "$UNSPLASH_BASE/photo-1540518614846-7eded433c457?w=800&q=80",
            descriptionEn = "Space-saving bunk bed with built-in study table & shelves below. Perfect for children's rooms.",
            descriptionKn = "ಕೆಳಗೆ ಅಧ್ಯಯನ ಮೇಜು ಮತ್ತು ಕಪಾಟುಗಳೊಂದಿಗೆ ಸ್ಥಳ-ಉಳಿತಾಯ ಬಂಕ್ ಮಂಚ.",
            styleTags = listOf("Bunk", "Kids Room", "Space Saving"),
            defaultLength = 6.5f, defaultWidth = 3.5f, defaultHeight = 6f
        ),
        FurnitureDesign(
            id = 8, nameEn = "Rustic Sheesham Bed", nameKn = "ರಷ್ಟಿಕ್ ಶೀಶಮ್ ಮಂಚ",
            category = FurnitureCategory.BED,
            imageUrl = "$UNSPLASH_BASE/photo-1588046130717-0eb0c9a3ba15?w=800&q=80",
            descriptionEn = "Solid Sheesham wood bed with natural grain finish. Rustic charm meets modern comfort.",
            descriptionKn = "ನೈಸರ್ಗಿಕ ಧಾನ್ಯ ಮುಗಿತದೊಂದಿಗೆ ಗಟ್ಟಿಯಾದ ಶೀಶಮ್ ಮರದ ಮಂಚ.",
            styleTags = listOf("Rustic", "Sheesham", "Natural"),
            defaultLength = 7f, defaultWidth = 5f, defaultHeight = 4f
        ),

        // ── CABINETS ───────────────────────────────────────────────────────
        FurnitureDesign(
            id = 9, nameEn = "TV Entertainment Unit", nameKn = "TV ಮನರಂಜನಾ ಘಟಕ",
            category = FurnitureCategory.CABINET,
            imageUrl = "$UNSPLASH_BASE/photo-1595428774223-ef52624120d2?w=800&q=80",
            descriptionEn = "Wall-mounted TV unit with open shelves and closed cabinets. LED back-panel ready. Modern floating design.",
            descriptionKn = "ತೆರೆದ ಕಪಾಟುಗಳು ಮತ್ತು ಮುಚ್ಚಿದ ಕ್ಯಾಬಿನೆಟ್‌ಗಳೊಂದಿಗೆ ಗೋಡೆಯ TV ಘಟಕ.",
            styleTags = listOf("TV Unit", "Floating", "Modern"),
            defaultLength = 6f, defaultWidth = 1.5f, defaultHeight = 2f
        ),
        FurnitureDesign(
            id = 10, nameEn = "Kitchen Base Cabinet", nameKn = "ಅಡುಗೆಮನೆ ಬೇಸ್ ಕ್ಯಾಬಿನೆಟ್",
            category = FurnitureCategory.CABINET,
            imageUrl = "$UNSPLASH_BASE/photo-1585771724684-38269d6639fd?w=800&q=80",
            descriptionEn = "Modular kitchen base cabinet with shutter doors and inner shelves. Plywood construction with laminate finish.",
            descriptionKn = "ಶಟರ್ ಬಾಗಿಲುಗಳು ಮತ್ತು ಒಳ ಕಪಾಟುಗಳೊಂದಿಗೆ ಮಾಡ್ಯುಲರ್ ಅಡುಗೆಮನೆ ಕ್ಯಾಬಿನೆಟ್.",
            styleTags = listOf("Kitchen", "Modular", "Plywood"),
            defaultLength = 4f, defaultWidth = 2f, defaultHeight = 3f
        ),
        FurnitureDesign(
            id = 11, nameEn = "Crockery Display Unit", nameKn = "ಕ್ರಾಕರಿ ಡಿಸ್‌ಪ್ಲೇ ಘಟಕ",
            category = FurnitureCategory.CABINET,
            imageUrl = "$UNSPLASH_BASE/photo-1567538096630-e0c55bd6374c?w=800&q=80",
            descriptionEn = "Glass-front display cabinet for crockery and décor. Teak frame with frosted glass shutters.",
            descriptionKn = "ಕ್ರಾಕರಿ ಮತ್ತು ಅಲಂಕಾರಕ್ಕಾಗಿ ಗಾಜಿನ ಮುಂಭಾಗದ ಡಿಸ್‌ಪ್ಲೇ ಕ್ಯಾಬಿನೆಟ್.",
            styleTags = listOf("Glass Front", "Display", "Dining Room"),
            defaultLength = 4f, defaultWidth = 1.5f, defaultHeight = 6f
        ),
        FurnitureDesign(
            id = 12, nameEn = "Sideboard Buffet Cabinet", nameKn = "ಸೈಡ್‌ಬೋರ್ಡ್ ಬಫೆ ಕ್ಯಾಬಿನೆಟ್",
            category = FurnitureCategory.CABINET,
            imageUrl = "$UNSPLASH_BASE/photo-1592198084033-aade902d1aae?w=800&q=80",
            descriptionEn = "Low sideboard with drawers and cabinets. Ideal for dining room storage with stylish wooden top.",
            descriptionKn = "ಡ್ರಾಯರ್‌ಗಳು ಮತ್ತು ಕ್ಯಾಬಿನೆಟ್‌ಗಳೊಂದಿಗೆ ಕಡಿಮೆ ಸೈಡ್‌ಬೋರ್ಡ್.",
            styleTags = listOf("Sideboard", "Drawers", "Dining"),
            defaultLength = 5f, defaultWidth = 1.5f, defaultHeight = 3f
        ),

        // ── TABLES ─────────────────────────────────────────────────────────
        FurnitureDesign(
            id = 13, nameEn = "6-Seater Dining Table", nameKn = "6-ಆಸನದ ಊಟದ ಮೇಜು",
            category = FurnitureCategory.TABLE,
            imageUrl = "$UNSPLASH_BASE/photo-1611269154421-4e27233ac5c5?w=800&q=80",
            descriptionEn = "Solid wood dining table for 6 people. Thick top, turned legs, and classic design that fits any home.",
            descriptionKn = "6 ಜನರಿಗೆ ಗಟ್ಟಿಯಾದ ಮರದ ಊಟದ ಮೇಜು. ದಪ್ಪ ಮೇಲ್ಭಾಗ, ತಿರುಗಿದ ಕಾಲುಗಳು.",
            styleTags = listOf("Dining", "6-Seater", "Classic"),
            defaultLength = 6f, defaultWidth = 3f, defaultHeight = 2.5f
        ),
        FurnitureDesign(
            id = 14, nameEn = "Glass Top Coffee Table", nameKn = "ಗ್ಲಾಸ್ ಟಾಪ್ ಕಾಫಿ ಟೇಬಲ್",
            category = FurnitureCategory.TABLE,
            imageUrl = "$UNSPLASH_BASE/photo-1604578762246-41134e37f9cc?w=800&q=80",
            descriptionEn = "Wooden base coffee table with tempered glass top. Elegant center-piece for your living room.",
            descriptionKn = "ಟೆಂಪರ್ಡ್ ಗ್ಲಾಸ್ ಮೇಲ್ಭಾಗದೊಂದಿಗೆ ಮರದ ಬೇಸ್ ಕಾಫಿ ಟೇಬಲ್.",
            styleTags = listOf("Coffee Table", "Glass Top", "Living Room"),
            defaultLength = 4f, defaultWidth = 2f, defaultHeight = 1.5f
        ),
        FurnitureDesign(
            id = 15, nameEn = "Study & Work Desk", nameKn = "ಅಧ್ಯಯನ ಮತ್ತು ಕೆಲಸದ ಮೇಜು",
            category = FurnitureCategory.TABLE,
            imageUrl = "$UNSPLASH_BASE/photo-1533090161767-e6ffed986c88?w=800&q=80",
            descriptionEn = "Ergonomic study desk with side shelves and a keyboard tray. Solid MDF with wood-grain laminate.",
            descriptionKn = "ಪಕ್ಕದ ಕಪಾಟುಗಳು ಮತ್ತು ಕೀಬೋರ್ಡ್ ಟ್ರೇ ಸಹಿತ ಎರ್ಗೋನಾಮಿಕ್ ಅಧ್ಯಯನ ಮೇಜು.",
            styleTags = listOf("Study", "Office", "MDF"),
            defaultLength = 4f, defaultWidth = 2f, defaultHeight = 2.5f
        ),
        FurnitureDesign(
            id = 16, nameEn = "Rustic Farmhouse Table", nameKn = "ರಷ್ಟಿಕ್ ಫಾರ್ಮ್‌ಹೌಸ್ ಮೇಜು",
            category = FurnitureCategory.TABLE,
            imageUrl = "$UNSPLASH_BASE/photo-1598300042247-d088f8ab3a91?w=800&q=80",
            descriptionEn = "Raw-edge solid wood farmhouse dining table. Unique grain pattern, seats 8. A statement piece.",
            descriptionKn = "ಕಚ್ಚಾ ಅಂಚಿನ ಗಟ್ಟಿಯಾದ ಮರದ ಫಾರ್ಮ್‌ಹೌಸ್ ಊಟದ ಮೇಜು. 8 ಜನರಿಗೆ.",
            styleTags = listOf("Farmhouse", "Raw Edge", "8-Seater"),
            defaultLength = 8f, defaultWidth = 3.5f, defaultHeight = 2.5f
        ),

        // ── WARDROBES ──────────────────────────────────────────────────────
        FurnitureDesign(
            id = 17, nameEn = "4-Door Sliding Wardrobe", nameKn = "4-ಬಾಗಿಲಿನ ಸ್ಲೈಡಿಂಗ್ ಅಲಮಾರ",
            category = FurnitureCategory.WARDROBE,
            imageUrl = "$UNSPLASH_BASE/photo-1558618666-fcd25c85cd64?w=800&q=80",
            descriptionEn = "Floor-to-ceiling 4-door sliding wardrobe with mirror panels, internal drawers and hanging space.",
            descriptionKn = "ಕನ್ನಡಿ ಫಲಕಗಳು, ಒಳ ಡ್ರಾಯರ್‌ಗಳು ಮತ್ತು ಹ್ಯಾಂಗಿಂಗ್ ಸ್ಥಳದೊಂದಿಗೆ 4-ಬಾಗಿಲಿನ ಸ್ಲೈಡಿಂಗ್ ಅಲಮಾರ.",
            styleTags = listOf("Sliding", "Mirror", "Floor-to-Ceiling"),
            defaultLength = 8f, defaultWidth = 2f, defaultHeight = 8f
        ),
        FurnitureDesign(
            id = 18, nameEn = "Walk-in Closet Unit", nameKn = "ವಾಕ್-ಇನ್ ಕ್ಲೋಸೆಟ್ ಘಟಕ",
            category = FurnitureCategory.WARDROBE,
            imageUrl = "$UNSPLASH_BASE/photo-1540553016722-983e3d1c4ffa?w=800&q=80",
            descriptionEn = "Open walk-in closet system with rods, shelves, and shoe rack. Customizable modular units.",
            descriptionKn = "ರಾಡ್‌ಗಳು, ಕಪಾಟುಗಳು ಮತ್ತು ಶೂ ರ್ಯಾಕ್‌ನೊಂದಿಗೆ ಮುಕ್ತ ವಾಕ್-ಇನ್ ಕ್ಲೋಸೆಟ್ ಸಿಸ್ಟಮ್.",
            styleTags = listOf("Walk-in", "Open Closet", "Modular"),
            defaultLength = 10f, defaultWidth = 2f, defaultHeight = 8f
        ),
        FurnitureDesign(
            id = 19, nameEn = "Classic 3-Door Wardrobe", nameKn = "ಕ್ಲಾಸಿಕ್ 3-ಬಾಗಿಲಿನ ಅಲಮಾರ",
            category = FurnitureCategory.WARDROBE,
            imageUrl = "$UNSPLASH_BASE/photo-1571781926291-c477ebfd024b?w=800&q=80",
            descriptionEn = "Traditional 3-door wardrobe in solid teak with carved panel detailing. Built to last generations.",
            descriptionKn = "ಕೆತ್ತಿದ ಫಲಕ ವಿವರಗಳೊಂದಿಗೆ ಗಟ್ಟಿಯಾದ ತೇಗದಲ್ಲಿ ಸಾಂಪ್ರದಾಯಿಕ 3-ಬಾಗಿಲಿನ ಅಲಮಾರ.",
            styleTags = listOf("Classic", "Teak", "Carved"),
            defaultLength = 6f, defaultWidth = 2f, defaultHeight = 7f
        ),
        FurnitureDesign(
            id = 20, nameEn = "Hinged Mirror Wardrobe", nameKn = "ಹಿಂಗ್ಡ್ ಮಿರರ್ ಅಲಮಾರ",
            category = FurnitureCategory.WARDROBE,
            imageUrl = "$UNSPLASH_BASE/photo-1556228578-0d85b1a4d571?w=800&q=80",
            descriptionEn = "2-door wardrobe with full-length hinged mirror doors. Plywood carcass with high-gloss laminate.",
            descriptionKn = "ಪೂರ್ಣ-ಉದ್ದದ ಹಿಂಗ್ಡ್ ಕನ್ನಡಿ ಬಾಗಿಲುಗಳೊಂದಿಗೆ 2-ಬಾಗಿಲಿನ ಅಲಮಾರ.",
            styleTags = listOf("Mirror", "High Gloss", "2-Door"),
            defaultLength = 5f, defaultWidth = 2f, defaultHeight = 7f
        )
    )

    fun getByCategory(category: FurnitureCategory): List<FurnitureDesign> =
        if (category == FurnitureCategory.ALL) designs
        else designs.filter { it.category == category }

    fun getById(id: Int): FurnitureDesign? = designs.firstOrNull { it.id == id }
}
