package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "showtimes",
    foreignKeys = [
        ForeignKey(
            entity = movie::class,
            parentColumns = ["movieId"],
            childColumns = ["movieId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = room::class,
            parentColumns = ["roomId"],
            childColumns = ["roomId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("movieId"), Index("roomId")]
)
data class Showtime(
    @PrimaryKey(autoGenerate = true) val showtimeId: Int = 0,
    val movieId: Int,
    val roomId: Int,
    val showDate: String,
    val startTime: String,
    val endTime: String,
    val price: Double
)