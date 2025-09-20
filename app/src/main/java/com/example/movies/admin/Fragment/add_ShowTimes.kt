    package com.example.movies.admin.Fragment

    import android.os.Bundle
    import android.util.Log
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import android.widget.Adapter
    import android.widget.ArrayAdapter
    import android.widget.Toast
    import androidx.fragment.app.Fragment
    import androidx.lifecycle.ViewModelProvider
    import com.example.movies.Data.Entity.Showtime
    import com.example.movies.admin.Activity.MainApp
    import com.example.movies.admin.Viewmodel.Moviemodel
    import com.example.movies.admin.Viewmodel.Roommodel_viewmodel
    import com.example.movies.admin.Viewmodel.ShowtimeViewmodel
    import com.example.movies.databinding.AddShowtimesMovieBinding
    import java.util.Locale

    class add_ShowTimes : Fragment() {
        private lateinit var binding: AddShowtimesMovieBinding
        private lateinit var viewmodel: ShowtimeViewmodel
        private lateinit var viewModelMovie: Moviemodel
        private lateinit var viewmodelroom: Roommodel_viewmodel
        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)
            viewModelMovie.getlistnamemovie().observe(viewLifecycleOwner) { listmovie ->
                val adapterlistname =
                    ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, listmovie)
                binding.autoCompleteMovie.setAdapter(adapterlistname)
            }
            viewmodelroom.listnameroom.observe(viewLifecycleOwner){
                listroom ->
                val adapterlistroom = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, listroom)
                binding.autoCompleteroom.setAdapter(adapterlistroom)
            }
            binding.etDate.setOnClickListener {
                val datePicker = com.example.movies.admin.TimeDate.GetDateAndTime(
                    parentFragmentManager,
                    requireContext()
                )
                datePicker.getDate { selectedTime ->
                    binding.etDate.setText(selectedTime)
                }
            }
            binding.etTime.setOnClickListener {
                val timePicker = com.example.movies.admin.TimeDate.GetDateAndTime(
                    parentFragmentManager,
                    requireContext()
                )
                timePicker.getTime { selectedTime ->
                    binding.etTime.setText(selectedTime)
                }
            }
            binding.btnallshowmtime.setOnClickListener {
                (activity as MainApp).replacefragment(ListShowtime(), addToBackStack = true)
            }
            binding.edtendTime.setOnClickListener {
                val timePicker = com.example.movies.admin.TimeDate.GetDateAndTime(
                    parentFragmentManager,
                    requireContext()
                )
                timePicker.getTime { selectedTime ->
                    binding.edtendTime.setText(selectedTime)
                }
                binding.btnAddShowtime.setOnClickListener {
                    val movie = binding.autoCompleteMovie.text.toString().trim()
                    val room = binding.autoCompleteroom.text.toString().trim()
                    val date = binding.etDate.text.toString().trim()
                    val time = binding.etTime.text.toString().trim()
                    val timeend = binding.edtendTime.text.toString().trim()
                    val price = binding.edtprice.text.toString().trim()

                    if (movie.isNotEmpty() && room.isNotEmpty() && date.isNotEmpty()
                        && time.isNotEmpty() && timeend.isNotEmpty() && price.isNotEmpty()
                    ) {
                        // observe idmovie
                        viewModelMovie.getIDbynamemovie(movie).observe(viewLifecycleOwner) { idmovie ->
                            // observe idroom
                            viewmodelroom.getidbynameroom(room).observe(viewLifecycleOwner) { idroom ->

                                if (idmovie == null || idroom == null) {
                                    Toast.makeText(requireContext(), "Phim hoặc phòng không tồn tại", Toast.LENGTH_SHORT).show()
                                    return@observe
                                }

                                val sdf = java.text.SimpleDateFormat("HH:mm", Locale.getDefault()).apply { isLenient = false }

                                try {
                                    val start = sdf.parse(time)
                                    val end = sdf.parse(timeend)
                                    if (start != null && end != null && start.before(end)) {
                                        val showtime = Showtime(
                                            movieId = idmovie[0],
                                            roomId = idroom[0],
                                            showDate = date,
                                            startTime = time,
                                            endTime = timeend,
                                            price = price.toDouble()
                                        )
                                        viewmodel.insertShowTime(showtime)
                                        Toast.makeText(requireContext(), "Thêm suất chiếu thành công!", Toast.LENGTH_SHORT).show()
                                    } else {
                                        Toast.makeText(requireContext(), "Giờ bắt đầu phải nhỏ hơn giờ kết thúc", Toast.LENGTH_SHORT).show()
                                    }
                                } catch (e: Exception) {
                                    Toast.makeText(requireContext(), "Sai định dạng giờ", Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    } else {
                        Toast.makeText(requireContext(), "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show()
                    }
                }


            }
        }
            override fun onCreateView(
                inflater: LayoutInflater,
                container: ViewGroup?,
                savedInstanceState: Bundle?
            ): View? {
                binding = AddShowtimesMovieBinding.inflate(inflater, container, false)
                viewmodel = ViewModelProvider(
                    requireActivity(),
                    ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
                ).get(
                    ShowtimeViewmodel::class.java
                )
                viewModelMovie = ViewModelProvider(
                    requireActivity(),
                    ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
                ).get(
                    Moviemodel::class.java
                )
                viewmodelroom = ViewModelProvider(requireActivity(), ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(
                    Roommodel_viewmodel::class.java)
                return binding.root
            }
        }
