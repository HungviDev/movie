package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.Data.Entity.room
import com.example.movies.admin.Activity.MainApp
import com.example.movies.admin.Viewmodel.Roommodel_viewmodel
import com.example.movies.databinding.AddRoomAdminBinding

class add_room_service : Fragment() {
    private lateinit var binding: AddRoomAdminBinding
    private lateinit var viewmodel: Roommodel_viewmodel
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnallroom.setOnClickListener {
            (activity as MainApp).replacefragment(ListRoom_service(), true)
        }
        binding.textaddseat.setOnClickListener {
            (activity as MainApp).replacefragment(add_seat_room(), true)
        }
        binding.btnAddRoom.setOnClickListener {
            val name = binding.edtRoomName.text.toString()
            val capacity = binding.edtCapacity.text.toString()
            val type = binding.edtType.text.toString()
            if(name.isNotEmpty() && capacity.isNotEmpty() && type.isNotEmpty()){
                val room = room(0,name,capacity.toInt(),type)
                viewmodel.insertroom(room)
                Toast.makeText(requireContext(), "Thêm phòng thành công", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(requireContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            }
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = AddRoomAdminBinding.inflate(inflater, container, false)
        viewmodel = ViewModelProvider(requireActivity(), ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(Roommodel_viewmodel::class.java)
        return binding.root
    }
}