    package com.example.movies.admin.Fragment

    import android.content.pm.PackageManager
    import android.net.Uri
    import android.os.Build
    import android.os.Bundle
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import android.widget.Toast
    import androidx.activity.result.contract.ActivityResultContracts
    import androidx.core.app.ActivityCompat
    import androidx.core.content.ContextCompat
    import androidx.fragment.app.Fragment
    import androidx.lifecycle.ViewModelProvider
    import com.example.movies.admin.Viewmodel.Moviemodel
    import com.example.movies.databinding.ActivityAddMovieBinding
    import android.Manifest
    import android.widget.ArrayAdapter
    import com.example.movies.Data.Entity.movie


    class add_movie : Fragment() {
        private lateinit var binding: ActivityAddMovieBinding
        private lateinit var viewModel: Moviemodel
        private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) {
            uri : Uri? ->
            if(uri!=null){
                viewModel.setImage(uri)
                binding.imagePreview.setImageURI(uri)
            }
            else{
                Toast.makeText(requireContext(), "No image selected", Toast.LENGTH_SHORT).show()
            }
        }

        override fun onCreateView(
            inflater: LayoutInflater,
            container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            viewModel = ViewModelProvider(requireActivity(),ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(Moviemodel::class.java)
            binding = com.example.movies.databinding.ActivityAddMovieBinding.inflate(inflater, container, false)
            return binding.root
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            binding.btnChooseImage.setOnClickListener {
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                    if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.READ_EXTERNAL_STORAGE)
                        != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(requireActivity(),
                            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE), 100)
                    } else {
                        pickImageLauncher.launch("image/*")
                    }
                } else {
                    pickImageLauncher.launch("image/*") // Android 13+ không cần request runtime nếu dùng picker
                }
            }
            viewModel.listgenre.observe(viewLifecycleOwner){
                listgenre ->
                val adapter = ArrayAdapter(requireActivity(),android.R.layout.simple_dropdown_item_1line,listgenre)
                binding.edtGenre.setAdapter(adapter)
            }
            binding.edtReleaseDate.setOnClickListener {
                val datePicker = com.example.movies.admin.TimeDate.GetDateAndTime(parentFragmentManager,requireContext())
                datePicker.getDate { selectedDate ->
                    binding.edtReleaseDate.setText(selectedDate)
                }
            }
            binding.btnSaveMovie.setOnClickListener {
                val images = viewModel.getimage().toString()
                val title = binding.edtTitle.text.toString()
                val genre = binding.edtGenre.text.toString()
                val duration = binding.edtDuration.text.toString()
                val releaseDate = binding.edtReleaseDate.text.toString()
                val language = binding.autoCompletelanguage.text.toString()
                val description = binding.edtDescription.text.toString()
                val trailer = binding.edtTrailer.text.toString()
                if(images.isNotEmpty() && title.isNotEmpty() && genre.isNotEmpty()
                    && duration.isNotEmpty() && releaseDate.isNotEmpty()
                    && language.isNotEmpty() && description.isNotEmpty() && trailer.isNotEmpty()){
                    val movie = movie(
                        images = images,
                        title = title,
                        genre = genre,
                        duration = duration.toDouble(),  // CHUYỂN sang Int
                        releaseDate = releaseDate,
                        language = language,
                        description = description,
                        trailer = trailer
                    )
                    viewModel.insertmovie(movie)
                    Toast.makeText(requireActivity(), "Thêm phim thành công !", Toast.LENGTH_SHORT).show()
                }
                else{
                    Toast.makeText(requireActivity(),"Vui lòng nhập đầy đủ dữ liệu", Toast.LENGTH_SHORT).show()
                }
            }

        }
    }