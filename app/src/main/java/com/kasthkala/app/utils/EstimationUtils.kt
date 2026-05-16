package com.kasthkala.app.utils

import kotlin.math.ceil

data class EstimationResult(
    val surfaceAreaSqFt: Float,
    val panelCount: Int,
    val woodCostRs: Float,
    val woodTypeName: String,
    val pricePerSqFt: Float
)

object EstimationUtils {
    private const val SHEET_SIZE_SQ_FT = 32f // Standard 4x8 ft plywood sheet

    /**
     * Calculates surface area for closed-box furniture (cabinet, wardrobe, bed frame box)
     * Formula: 2(lw + lh + wh)
     */
    fun closedBoxArea(l: Float, w: Float, h: Float): Float =
        2f * (l * w + l * h + w * h)

    /**
     * Surface area for open-top furniture (tables, shelves)
     * Formula: lw + 2(lh + wh)
     */
    fun openTopArea(l: Float, w: Float, h: Float): Float =
        l * w + 2f * (l * h + w * h)

    /**
     * Surface area for sofa frame (simplified: front + back + sides + seat)
     * Formula: 2(lh + wh) + lw
     */
    fun sofaFrameArea(l: Float, w: Float, h: Float): Float =
        2f * (l * h + w * h) + l * w

    /**
     * Number of 4x8 ft sheets needed (rounded up)
     */
    fun sheetsNeeded(sqFt: Float): Int =
        ceil(sqFt / SHEET_SIZE_SQ_FT).toInt()

    /**
     * Total wood cost
     */
    fun woodCost(sqFt: Float, pricePerSqFt: Float): Float =
        sqFt * pricePerSqFt

    /**
     * Full estimation based on furniture type
     */
    fun estimate(
        type: FurnitureType,
        length: Float,
        width: Float,
        height: Float,
        pricePerSqFt: Float,
        woodName: String
    ): EstimationResult {
        val area = when (type) {
            FurnitureType.SOFA -> sofaFrameArea(length, width, height)
            FurnitureType.BED, FurnitureType.CABINET, FurnitureType.WARDROBE ->
                closedBoxArea(length, width, height)
            FurnitureType.TABLE -> openTopArea(length, width, height)
        }
        return EstimationResult(
            surfaceAreaSqFt = area,
            panelCount = sheetsNeeded(area),
            woodCostRs = woodCost(area, pricePerSqFt),
            woodTypeName = woodName,
            pricePerSqFt = pricePerSqFt
        )
    }
}

enum class FurnitureType { SOFA, BED, CABINET, TABLE, WARDROBE }
