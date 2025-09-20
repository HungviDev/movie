package com.example.movies.Data.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.movies.Data.Entity.Showtime
import com.example.movies.Data.Entity.ShowtimeWithMovie

@Dao
interface ShowtimeDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShowtime(sHowtime: Showtime)
    @Query("Select * from showtimes")
    fun getShowtime() : LiveData<List<Showtime>>
    @Query("Select mv.title, r.name, st.showDate, st.startTime,st.endTime, st.price from movie as mv inner join showtimes as st inner join room as r on mv.movieId = st.movieId and st.roomId = r.roomId")
    fun getshowtimewithmovie() :LiveData<List<ShowtimeWithMovie>>
    @Query("Select mv.title, r.name, st.showDate, st.startTime,st.endTime, st.price from movie as mv inner join showtimes as st inner join room as r on mv.movieId = st.movieId and st.roomId = r.roomId where mv.title = :name")
    fun getshowtimebymovie(name:String)  : LiveData<List<ShowtimeWithMovie>>
}