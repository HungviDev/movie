package com.example.movies.admin.Adapter

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.bumptech.glide.Glide
import com.example.movies.Data.Entity.Service
import com.example.movies.Data.Entity.movie

import com.example.movies.databinding.ItemLayoutServiceBinding

class Adapterlistserice(private val listservice: List<Service>, private val context: Context) : BaseAdapter() {
    private lateinit var binding: ItemLayoutServiceBinding
    override fun getCount(): Int {
        return listservice.size
    }

    override fun getItem(p0: Int): Any? {
        return listservice[p0]
    }

    override fun getItemId(p0: Int): Long {
       return p0.toLong()
    }

    override fun getView(
        p0: Int,
        p1: View?,
        p2: ViewGroup?
    ): View? {
        binding = ItemLayoutServiceBinding.inflate(LayoutInflater.from(context), p2, false)
        val item = listservice[p0]
        var uri = Uri.parse(item.image)
        Glide.with(context).load(uri).into(binding.imgService)
        binding.txtServiceName.text = item.name
        binding.txtServicePrice.text = "${item.price} VND"
        binding.txtServiceQuantity.text = "SL: ${item.quantity}"
        binding.txtServiceType.text = item.type
        return binding.root
    }
}