package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.Data.Entity.movie
import com.example.movies.admin.Activity.MainApp
import com.example.movies.admin.Adapter.AdapterListShowTime
import com.example.movies.admin.Adapter.Adapterlistviewmovie
import com.example.movies.admin.Adapter.ViewPagerAdapter
import com.example.movies.admin.Controler.OnclickMovie
import com.example.movies.admin.Viewmodel.Moviemodel
import com.example.movies.databinding.MovieAdminBinding

class Movie : Fragment(), OnclickMovie {
    private lateinit var binding: MovieAdminBinding
    private lateinit var adapterlistviewmovie: Adapterlistviewmovie
    private lateinit var viewmodel: Moviemodel
    private lateinit var viewpageradapter: ViewPagerAdapter
    private lateinit var adapter: AdapterListShowTime
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewmodel = ViewModelProvider(
            requireActivity(),
            ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
        ).get(Moviemodel::class.java)

        binding = MovieAdminBinding.inflate(inflater, container, false)

        // Khởi tạo adapter 1 lần
        adapterlistviewmovie = Adapterlistviewmovie(mutableListOf(), requireContext(),this)
        binding.listMovieAdmin.adapter = adapterlistviewmovie

        viewpageradapter = ViewPagerAdapter(mutableListOf(), requireContext())
        binding.viewPager2.adapter = viewpageradapter
        binding.dotsIndicator.attachTo(binding.viewPager2) // chỉ attach 1 lần
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewmodel.listmovie.observe(viewLifecycleOwner) { movies ->
            adapterlistviewmovie.updatemoive(movies)

            // Update dữ liệu cho viewpageradapter mà không khởi tạo mới
            viewpageradapter.updateMovies(movies.toMutableList())
        }
        binding.listMovieAdmin.setOnItemClickListener { parent, view, position, id ->
            Toast.makeText(requireContext(), "Click $id", Toast.LENGTH_SHORT).show()
        }
        binding.addMovieAdmin.setOnClickListener {
            (activity as MainApp).replacefragment(add_movie(), true)
        }
        binding.addScheduleAdmin.setOnClickListener {
            (activity as MainApp).replacefragment(add_ShowTimes(), true)
        }
    }

    override fun OnclickShowtime(item: movie) {
        Toast.makeText(requireContext(), "Clicked: ${item.title}", Toast.LENGTH_SHORT).show()
        val fragment = ListShowtime()
        val bundle = Bundle()
        bundle.putString("title", item.title)
        fragment.arguments = bundle
        (activity as MainApp).replacefragment(fragment, true)
    }
}
