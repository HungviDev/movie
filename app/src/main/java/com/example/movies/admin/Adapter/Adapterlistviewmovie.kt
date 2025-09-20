package com.example.movies.admin.Adapter

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.bumptech.glide.Glide
import com.example.movies.Data.Entity.movie
import com.example.movies.R
import com.example.movies.admin.Controler.OnclickMovie

class Adapterlistviewmovie(private val listmovie: MutableList<movie>, private val context: Context,private val listener: OnclickMovie) : BaseAdapter() {
    override fun getCount(): Int {
        return listmovie.size
    }

    override fun getItem(p0: Int): Any? {
        return listmovie[p0]
    }

    override fun getItemId(p0: Int): Long {
        return p0.toLong()
    }
    fun updatemoive(movies: List<movie>){
        listmovie.clear()
        listmovie.addAll(movies)
        notifyDataSetChanged()
    }
    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {
        val view = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie_admin, parent, false)
        val movie = listmovie[position]
        val imageView = view.findViewById<android.widget.ImageView>(R.id.imageitemadmin)
        val namemovie = view.findViewById<android.widget.TextView>(R.id.namemovieadmin)
        val subinfo = view.findViewById<android.widget.TextView>(R.id.subInfo)
        val tvlistshowtime = view.findViewById<android.widget.TextView>(R.id.tvlistshowtime)
        tvlistshowtime.setOnClickListener {
            listener?.OnclickMovie(movie)
        }
        val uri =Uri.parse(movie.images)

        Glide.with(context)
            .load(uri)
            .into(imageView)
        namemovie.text = movie.title
        subinfo.text = "${movie.genre} • ${movie.releaseDate} • ${movie.duration} phút"
        return view
    }


}