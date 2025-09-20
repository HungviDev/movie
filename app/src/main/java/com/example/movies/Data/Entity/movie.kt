package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movie")
data class movie (
    @PrimaryKey(autoGenerate = true) val movieId: Int = 0,
    val images: String,
    val title: String,
    val genre: String,
    val duration: Double,
    val releaseDate: String,
    val language: String,
    val description: String,
    val trailer: String
)
