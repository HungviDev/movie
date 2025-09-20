package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "showtimeseat",
    foreignKeys = [
        ForeignKey(
            entity = seat::class,
            parentColumns = ["seatId"],
            childColumns = ["seatId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Showtime::class,
            parentColumns = ["showtimeId"],
            childColumns = ["showtimeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Showtimeseat(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val showtimeId: Int,
    val seatId: Int,
    val status: String, // AVAILABLE / BOOKED / HOLD
    val userid : Int
)
