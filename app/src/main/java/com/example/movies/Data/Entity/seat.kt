package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.movies.Data.Enum.SeatType
import com.example.movies.Data.Enum.Status

@Entity(
    tableName = "seats",
    foreignKeys = [ForeignKey(
        entity = room::class,
        parentColumns = ["roomId"],
        childColumns = ["roomId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("roomId")]
)
data class seat(
    @PrimaryKey(autoGenerate = true) val seatId: Int = 0,
    val name: String,
    val roomId: Int,
    val seatType: SeatType,
    val status: Status
)