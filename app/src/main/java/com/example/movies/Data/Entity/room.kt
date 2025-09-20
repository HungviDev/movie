package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "room")
data class room (
    @PrimaryKey(autoGenerate = true) val roomId: Int = 0,
    val name: String,
    val capacity: Int,
    val type: String
)
