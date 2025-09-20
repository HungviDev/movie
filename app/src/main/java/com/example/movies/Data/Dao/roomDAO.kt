package com.example.movies.Data.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.movies.Data.Entity.room

@Dao
interface roomDAO {
    @Insert (onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(room: room)
    @Query("SELECT * FROM room")
    fun getlistroom() : LiveData<List<room>>
    @Query ("Select name from room")
    fun getlistnameroom() :LiveData<List<String>>
    @Query("Select roomId from room where name = :name")
    fun getidroom(name: String) : LiveData<List<Int>>
    @Query("Select capacity from room where name = :name")
    fun getcapacityroom(name: String) : LiveData<List<Int>>
}