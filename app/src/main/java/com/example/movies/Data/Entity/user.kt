package com.example.movies.Data.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class user (
    @PrimaryKey(autoGenerate = true) val userId: Int = 0,
    val name: String,
    val email: String,
    val password: String,
    val phone: String,
    val role: String
    )