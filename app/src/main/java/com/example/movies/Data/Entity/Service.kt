package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "services")
data class Service(
    @PrimaryKey(autoGenerate = true) val serviceId: Int = 0,
    val name: String,
    val image: String,
    val quantity: Int,
    val price: Double,
    val type: String
)