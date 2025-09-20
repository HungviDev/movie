package com.example.movies.Data.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.movies.Data.Entity.Service

@Dao
interface serviceDAO {
    @Query("Select * from services")
    fun getlistservice() : LiveData<List<Service>>
    @Insert
    suspend fun insertservice(service: Service)
}