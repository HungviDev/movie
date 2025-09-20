package com.example.movies.admin.Adapter

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movies.Data.Entity.movie
import com.example.movies.R

class ViewPagerAdapter(private val movie: MutableList<movie>,private val context: Context) :
    RecyclerView.Adapter<ViewPagerAdapter.ImageViewHolder>() {

    class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageitem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val movie = movie[position]
        var uri = Uri.parse(movie.images)
        Glide.with(context)
            .load(uri)
            .into(holder.imageView)
    }
    fun updateMovies(newList: MutableList<movie>) {
        movie.clear()           // Xóa danh sách cũ
        movie.addAll(newList)   // Thêm dữ liệu mới
        notifyDataSetChanged()  // Thông báo adapter cập nhật
    }

    override fun getItemCount(): Int = movie.size
}
