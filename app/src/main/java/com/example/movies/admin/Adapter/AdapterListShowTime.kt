package com.example.movies.admin.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.bumptech.glide.Glide
import com.example.movies.Data.Entity.Showtime
import com.example.movies.Data.Entity.ShowtimeWithMovie
import com.example.movies.R
import com.example.movies.admin.Controler.OnclickShowtimeroom
import com.example.movies.databinding.ItemLayoutServiceBinding
import com.example.movies.databinding.ItemShowtimemovieBinding

class AdapterListShowTime(
    private val context: Context,
    private val listShowTime: List<ShowtimeWithMovie>,
    private val onclickShowtimeroom: OnclickShowtimeroom
) : BaseAdapter() {

    override fun getCount(): Int = listShowTime.size

    override fun getItem(position: Int): Any = listShowTime[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val binding = ItemShowtimemovieBinding.inflate(LayoutInflater.from(context), parent, false)

        val showTime = listShowTime[position]

        binding.tvMovieTitle.text = showTime.title ?: ""
        binding.tvRoomDate.text = "${showTime.name ?: ""} • ${showTime.showDate ?: ""}"
        binding.tvShowtime.text = "${showTime.startTime ?: ""} - ${showTime.endTime ?: ""}"
        binding.tvPrice.text = "Giá: ${showTime.price ?: 0} VND"
        binding.tvSeeAll.setOnClickListener {
            onclickShowtimeroom.onClickShowtimeroom(showTime)
        }
        return binding.root
    }
}
