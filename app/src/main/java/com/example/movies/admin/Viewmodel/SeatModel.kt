package com.example.movies.admin.Viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.movies.Data.Dao.seatDAO
import com.example.movies.Data.Entity.seat
import com.example.movies.Data.Local.database
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SeatModel(application: Application) : AndroidViewModel(application) {
    private val listseat : LiveData<List<seat>>
    var seatDAO: seatDAO

    init {
        val database = database.getDatabase(application)
        seatDAO = database.seatDao()
        listseat = seatDAO.getlistseat()
    }

    fun insertseat(seat : seat){
       viewModelScope.launch(Dispatchers.IO) {
           seatDAO.insertseat(seat)
       }
    }
    fun getlistnameseat() : LiveData<List<seat>>{
        return listseat
    }
    fun getSeatsByRoomId(roomId: Int): LiveData<List<seat>> {
        return seatDAO.getSeatsByRoomId(roomId)
    }
    fun getlistseatbyname(name: String): LiveData<List<seat>> {
        return seatDAO.getlistseatbyname(name)
    }

}