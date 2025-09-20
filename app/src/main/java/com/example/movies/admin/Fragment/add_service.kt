package com.example.movies.admin.Fragment

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.Data.Entity.Service
import com.example.movies.admin.Viewmodel.serviceviewmodel
import com.example.movies.databinding.AddServiceBinding

class add_service : Fragment() {
    private lateinit var binding: AddServiceBinding
    private lateinit var viewmodel: serviceviewmodel
    private val getimage = registerForActivityResult(ActivityResultContracts.GetContent()){
        uri : Uri? ->
        if(uri!=null){
            viewmodel.setimage(uri)
            binding.imgPreview.setImageURI(viewmodel.getimage())
        }
        else{
            Toast.makeText(requireContext(), "No image selected", Toast.LENGTH_SHORT).show()
        }
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnChooseImage.setOnClickListener {
            getimage.launch("image/*")
        }
        binding.btnAddService.setOnClickListener {
            val image = viewmodel.getimage().toString()
            val title = binding.etServiceName.text.toString()
            val quantity = binding.etServiceQuantity.text.toString()
            val price = binding.etServicePrice.text.toString()
            val serviceType = binding.autocompleteservice.text.toString()
            if(image.isNotEmpty() && title.isNotEmpty() && quantity.isNotEmpty() && serviceType.isNotEmpty()){
                val service = Service(
                    name = title,
                    image = image,
                    quantity = quantity.toInt(),
                    price = price.toDouble(),
                    type = serviceType
                )
                viewmodel.insertservice(service)
                Toast.makeText(requireActivity(), "Thêm dịch vụ thành công !", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(requireActivity(),"Vui lòng nhập đầy đủ dữ liệu", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = AddServiceBinding.inflate(inflater, container, false)
        viewmodel = ViewModelProvider(requireActivity(),ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(serviceviewmodel::class.java)
        return binding.root
    }
}