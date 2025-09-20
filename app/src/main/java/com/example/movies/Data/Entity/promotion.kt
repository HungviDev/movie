package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "promotions")

data class promotion (
    @PrimaryKey(autoGenerate = true) val promoId: Int = 0,
    val code: String,
    val description: String,
    val discountPercent: Double,
    val startDate: String,
    val endDate: String
)