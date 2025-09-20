package com.example.movies.admin.Viewmodel

import android.app.Application

import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.movies.Data.Dao.ShowtimeDAO
import com.example.movies.Data.Entity.Showtime
import com.example.movies.Data.Entity.ShowtimeWithMovie
import com.example.movies.Data.Local.database
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ShowtimeViewmodel(application: Application) : AndroidViewModel(application ) {
    private var listshowtime : LiveData<List<Showtime>>
    private val ShowtimeDao : ShowtimeDAO
    public val showtimemovie : LiveData<List<ShowtimeWithMovie>>
    init {
        val database = database.getDatabase(application)
        ShowtimeDao = database.showtimeDao()
        listshowtime = ShowtimeDao.getShowtime()
        showtimemovie = ShowtimeDao.getshowtimewithmovie()

    }
    fun insertShowTime(showtime: Showtime) {
       viewModelScope.launch(Dispatchers.IO) {
           ShowtimeDao.insertShowtime(showtime)
       }
    }
    fun getShowTime() : LiveData<List<Showtime>>{
        return listshowtime
    }
    fun getlistshowtimebyname(name:String): LiveData<List<ShowtimeWithMovie>> {
        return ShowtimeDao.getshowtimebymovie(name)
    }
}