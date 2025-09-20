package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// Ticket.kt
@Entity(
    tableName = "tickets",
    foreignKeys = [
        ForeignKey(
            entity = Showtime::class,
            parentColumns = ["showtimeId"],
            childColumns = ["showtimeId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = seat::class,
            parentColumns = ["seatId"],
            childColumns = ["seatId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = user::class,
            parentColumns = ["userId"],
            childColumns = ["userId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = invoice::class,
            parentColumns = ["invoiceId"],
            childColumns = ["invoiceId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("showtimeId"), Index("seatId"), Index("userId")]
)
data class ticket(
    @PrimaryKey(autoGenerate = true) val ticketId: Int = 0,
    val showtimeId: Int,
    val seatId: Int,
    val userId: Int?,
    val bookingTime: String,
    val price: Double,
    val status: String,
    val invoiceId: Int
)

