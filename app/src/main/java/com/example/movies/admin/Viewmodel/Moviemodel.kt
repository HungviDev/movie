package com.example.movies.admin.Viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.movies.Data.Dao.movieDAO
import com.example.movies.Data.Entity.ShowtimeWithMovie
import com.example.movies.Data.Entity.movie
import com.example.movies.Data.Local.database
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Moviemodel(application: Application) : AndroidViewModel(application) {

    var imageUri: Uri? = null
    private val movieDao: movieDAO

    // LiveData chứa danh sách phim
    val listmovie: LiveData<List<movie>>
    val listgenre: LiveData<List<String>>
    val listnameMovie: LiveData<List<String>>


    init {
        val db = database.getDatabase(application)
        movieDao = db.movieDao()
        listmovie = movieDao.getMovie()   // lấy LiveData từ DAO
        listgenre = movieDao.getGener()
        listnameMovie = movieDao.getlistnamemovie()

    }

    fun setImage(uri: Uri) {
        imageUri = uri
    }

    fun getimage(): Uri? {
        return imageUri
    }

    fun insertmovie(movie: movie) {
        viewModelScope.launch(Dispatchers.IO) {
            movieDao.insertMovie(movie)
        }
    }

    fun getIDbynamemovie(name: String): LiveData<List<Int>> {
        return movieDao.getidmoviebyname(name)
    }
    fun getlistnamemovie() : LiveData<List<String>>{
        return listnameMovie
    }

}