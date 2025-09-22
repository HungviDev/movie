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
        val binding: ItemSeatBinding
        val view: View

        if (convertView == null) {
            binding = ItemSeatBinding.inflate(android.view.LayoutInflater.from(context), parent, false)
            view = binding.root
            view.tag = binding
        } else {
            binding = convertView.tag as ItemSeatBinding
            view = convertView
        }

        val item = seats[position]
        binding.tvSeat.text = item.name

        // Mặc định
        binding.tvSeat.setBackgroundColor(ContextCompat.getColor(context, R.color.seat_normal))

        // Loại ghế
        when (item.seatType) {
            SeatType.VIP -> binding.tvSeat.setBackgroundColor(ContextCompat.getColor(context, R.color.seat_vip))
            SeatType.NORMAL -> binding.tvSeat.setBackgroundColor(ContextCompat.getColor(context, R.color.seat_normal))
            else -> {} // phòng khi null
        }

        // Trạng thái ghế
        when (item.status) {
            Status.BOOKED -> binding.tvSeat.setBackgroundColor(ContextCompat.getColor(context, R.color.seat_booked))
            else -> {} // Available thì giữ nguyên
        }
        return view
    }

}
