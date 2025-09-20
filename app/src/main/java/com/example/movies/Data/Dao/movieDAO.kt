package com.example.movies.Data.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.movies.Data.Entity.ShowtimeWithMovie
import com.example.movies.Data.Entity.movie

@Dao
interface movieDAO {
    @Insert (onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: movie)
    @Query("SELECT * FROM movie")
    fun getMovie(): LiveData<List<movie>>
    @Query("SELECT genre FROM movie")
    fun getGener() : LiveData<List<String>>
    @Query("Select movieId from movie where title = :name")
    fun getidmoviebyname(name : String) : LiveData<List<Int>>
    @Query("Select title from movie")
    fun getlistnamemovie() : LiveData<List<String>>
    @Query("Select language from movie")
    fun getlistlanguage(): LiveData<List<String>>

}