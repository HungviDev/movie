package com.example.movies.admin.Adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import androidx.core.content.ContextCompat
import com.example.movies.Data.Entity.seat
import com.example.movies.Data.Enum.SeatType
import com.example.movies.Data.Enum.Status
import com.example.movies.R
import com.example.movies.databinding.ItemSeatBinding

class AdapterSeat(
    private val context: Context,
    private val seats: List<seat>
) : BaseAdapter() {

    override fun getCount(): Int = seats.size

    override fun getItem(position: Int): Any = seats[position]
    override fun getItemId(p0: Int): Long {
        return p0.toLong()
    }
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val binding = ItemSeatBinding.inflate(android.view.LayoutInflater.from(context), parent, false)
        val item = seats[position]

        binding.tvSeat.text = item.name

        // Xử lý màu ghế
        when {
            item.seatType == SeatType.VIP -> {
                binding.tvSeat.setBackgroundColor(ContextCompat.getColor(context, R.color.seat_vip))
            }
            item.seatType == SeatType.NORMAL -> {
                binding.tvSeat.setBackgroundColor(ContextCompat.getColor(context, R.color.seat_normal))
            }
        }

        return binding.root
    }
}
