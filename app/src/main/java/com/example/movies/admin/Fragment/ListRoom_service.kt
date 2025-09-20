package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.admin.Adapter.AdapterListRoom
import com.example.movies.admin.Viewmodel.Roommodel_viewmodel
import com.example.movies.databinding.ListRoomServiceBinding

class ListRoom_service : Fragment() {
    private lateinit var adapter: AdapterListRoom
    private lateinit var viewmodel : Roommodel_viewmodel
    private lateinit var binding: ListRoomServiceBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ListRoomServiceBinding.inflate(inflater, container, false)
        viewmodel = ViewModelProvider(
            requireActivity(),
            ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
        ).get(Roommodel_viewmodel::class.java)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewmodel.listroom.observe(viewLifecycleOwner){
            listroom ->
            adapter = AdapterListRoom(requireContext(), listroom)
            binding.listRoom.adapter = adapter
        }
    }
}