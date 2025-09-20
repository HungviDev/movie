package com.example.movies.admin.Viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.movies.Data.Dao.roomDAO
import com.example.movies.Data.Entity.room
import com.example.movies.Data.Local.database
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Roommodel_viewmodel(application: Application) : AndroidViewModel(application) {
    var listroom: LiveData<List<room>>
    var listnameroom : LiveData<List<String>>
    var roomDao: roomDAO
    init {
        val database = database.getDatabase(application)
        roomDao = database.roomDao()
        listroom = roomDao.getlistroom()
        listnameroom = roomDao.getlistnameroom()
    }
    fun insertroom(room: room){
        viewModelScope.launch(Dispatchers.IO) {
            roomDao.insert(room)
        }
    }
    fun getidbynameroom(name: String) : LiveData<List<Int>>{
        return roomDao.getidroom(name)
    }
    fun getcapacitybynameroom(name: String) : LiveData<List<Int>>{
        return roomDao.getcapacityroom(name)
    }
}