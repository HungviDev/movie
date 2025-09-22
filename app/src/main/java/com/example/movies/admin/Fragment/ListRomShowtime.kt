package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.admin.Adapter.AdapterSeat
import com.example.movies.admin.Viewmodel.SeatModel
import com.example.movies.databinding.ListSeatRomshowmtimeAdminBinding

class ListRomShowtime : Fragment(){
    private lateinit var binding: ListSeatRomshowmtimeAdminBinding
    private lateinit var adapter : AdapterSeat
    private lateinit var viewmodel : SeatModel
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ListSeatRomshowmtimeAdminBinding.inflate(inflater, container, false)
        viewmodel = ViewModelProvider(requireActivity(), ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(SeatModel::class.java)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val name = arguments?.getString("nameroom")
        val title = arguments?.getString("title")
        binding.tvMovieName.text = "Tên phim : $title"
        binding.tvMovieName.text = "Phòng : +$name"
        viewmodel.getlistseatbyname(name!!).observe(viewLifecycleOwner){
            listseat ->
            adapter = AdapterSeat(requireContext(),listseat)
            binding.listnameseat.adapter = adapter
        }
    }
}