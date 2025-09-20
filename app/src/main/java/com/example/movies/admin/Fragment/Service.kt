package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.admin.Activity.MainApp
import com.example.movies.admin.Adapter.Adapterlistserice
import com.example.movies.admin.Viewmodel.serviceviewmodel
import com.example.movies.databinding.FragmentServiceBinding

class Service : Fragment() {
    private lateinit var binding: FragmentServiceBinding
    private lateinit var adapter: Adapterlistserice
    private lateinit var viewmodel: serviceviewmodel
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentServiceBinding.inflate(inflater, container, false)
        viewmodel = ViewModelProvider(requireActivity(),ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(serviceviewmodel::class.java)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewmodel.listservice.observe(viewLifecycleOwner){
            listservice ->
            adapter = Adapterlistserice(listservice,requireContext())
            binding.listService.adapter = adapter
        }
        binding.textaddservice.setOnClickListener {
            (activity as MainApp).replacefragment(add_service(),true)
        }
        binding.textaddroom.setOnClickListener {
            (activity as MainApp).replacefragment(add_room_service(),true)
        }
    }
}