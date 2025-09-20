package com.example.movies.admin.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.example.movies.Data.Entity.room
import com.example.movies.databinding.ItemRoomBinding

class AdapterListRoom(private val context: Context, private val listRoom: List<room>) : BaseAdapter() {
    override fun getCount(): Int {
        return listRoom.size
    }

    override fun getItem(p0: Int): Any? {
        return listRoom[0]
    }

    override fun getItemId(p0: Int): Long {
        return listRoom[0].roomId.toLong()
    }

    override fun getView(
        p0: Int,
        p1: View?,
        p2: ViewGroup?
    ): View? {
       val binding = ItemRoomBinding.inflate(LayoutInflater.from(context), p2, false)
        binding.txtRoomName.text = listRoom[p0].name
        binding.txtRoomCapacity.text = "Sức chứa: ${listRoom[p0].capacity}"
        binding.txtRoomType.text = "Loại: ${listRoom[p0].type}"
        return binding.root
    }
}