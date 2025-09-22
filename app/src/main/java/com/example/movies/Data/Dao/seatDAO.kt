package com.example.movies.Data.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.movies.Data.Entity.seat

@Dao
interface seatDAO {
    @Insert (onConflict = androidx.room.OnConflictStrategy.REPLACE)
    suspend fun insertseat(seat: seat)
    @androidx.room.Query("SELECT * FROM seats ORDER BY name ASC ")
    fun getlistseat() : LiveData<List<seat>>
    @Query("SELECT * FROM seats WHERE roomId = :roomId ")
    fun getSeatsByRoomId(roomId: Int): LiveData<List<seat>>
    @Query("SELECT * FROM seats WHERE name = :name")
    fun getlistseatbyname(name: String): LiveData<List<seat>>
}