package com.kasthkala.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class QuoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val designName: String,
    val woodType: String,
    val materialCost: Float,
    val laborCost: Float,
    val polishCost: Float,
    val hardwareCost: Float,
    val marginPercent: Float,
    val totalAmount: Float,
    val notes: String,
    val createdAt: Long = System.currentTimeMillis()
)
