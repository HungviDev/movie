package com.example.movies.admin.Viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.movies.Data.Dao.serviceDAO
import com.example.movies.Data.Entity.Service
import com.example.movies.Data.Local.database
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class serviceviewmodel(application: Application) : AndroidViewModel(application) {
    val listservice: LiveData<List<Service>>
    private val serviceDao: serviceDAO
    private var uri: Uri? = null

    init {
        val db = database.getDatabase(application)
        serviceDao = db.serviceDao()
        listservice = serviceDao.getlistservice()
    }

    fun insertservice(service: Service) {
        viewModelScope.launch(Dispatchers.IO) {
            serviceDao.insertservice(service)
        }
    }

    fun setimage(urii: Uri) {
        uri = urii
    }

    fun getimage(): Uri? = uri
}
