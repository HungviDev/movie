package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "invoices")
data class invoice(
    @PrimaryKey(autoGenerate = true) val invoiceId: Int = 0,
    val userId: Int?,
    val promoId: Int?,
    val totalAmount: Double,
    val discount: Double,
    val finalAmount: Double,
    val paymentMethod: String,
    val createdAt: String
)