package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.Data.Entity.ShowtimeWithMovie
import com.example.movies.admin.Adapter.AdapterListShowTime
import com.example.movies.admin.Controler.OnclickShowtimeroom
import com.example.movies.admin.Viewmodel.ShowtimeViewmodel
import com.example.movies.databinding.ListShowtimesBinding

class ListShowtime : Fragment(), OnclickShowtimeroom {
    private lateinit var binding: ListShowtimesBinding
    private lateinit var adapter : AdapterListShowTime
    private lateinit var viewmodel: ShowtimeViewmodel
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding  = ListShowtimesBinding.inflate(inflater, container, false)
        viewmodel = ViewModelProvider(requireActivity(), ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(ShowtimeViewmodel::class.java)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val title = arguments?.getString("title")
        if(title!=null){
            viewmodel.getlistshowtimebyname(title).observe(viewLifecycleOwner){
                listshowtime ->
                adapter = AdapterListShowTime(requireContext(), listshowtime,this)
                binding.listshowmtime.adapter = adapter
            }
        }
        else{
            viewmodel.showtimemovie.observe(viewLifecycleOwner){
                listshowtime ->
                adapter = AdapterListShowTime(requireContext(),listshowtime,this)
                binding.listshowmtime.adapter = adapter
            }
        }
    }

    override fun onClickShowtimeroom(showtime: ShowtimeWithMovie) {
        val fragment = ListRomShowtime()
        val bundle = Bundle()
        bundle.putString("nameroom",showtime.name)
        bundle.putString("title",showtime.title)
        fragment.arguments = bundle
        (activity as com.example.movies.admin.Activity.MainApp).replacefragment(fragment,true)
    }
}