package com.example.movies.admin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.movies.Data.Entity.seat
import com.example.movies.Data.Enum.SeatType
import com.example.movies.Data.Enum.Status
import com.example.movies.admin.Adapter.AdapterSeat
import com.example.movies.admin.Viewmodel.Roommodel_viewmodel
import com.example.movies.databinding.SeatRoomServiceBinding

class add_seat_room : Fragment() {
    private lateinit var viewmodelroom: Roommodel_viewmodel
    private lateinit var viewmodelseat: com.example.movies.admin.Viewmodel.SeatModel
    private lateinit var binding : SeatRoomServiceBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // load danh sách phòng vào AutoCompleteTextView
        viewmodelroom.listnameroom.observe(viewLifecycleOwner) { listroom ->
            val adapterlistroom = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_list_item_1,
                listroom
            )
            binding.autoRoomName.setAdapter(adapterlistroom)
        }
        binding.autoRoomName.setOnItemClickListener { _, _, position, _ ->
            val selectedRoom = binding.autoRoomName.adapter.getItem(position).toString()
            viewmodelroom.getcapacitybynameroom(selectedRoom).observe(viewLifecycleOwner) { listcapacity ->
                if (listcapacity.isNotEmpty()) {
                    binding.edquantityseat.setText(listcapacity[0].toString())
                }
            }
        }

        // nút thêm ghế
        binding.btnaddseat.setOnClickListener {
            val nameroom = binding.autoRoomName.text.toString().trim()
            val seatQuantity = binding.edquantityseat.text.toString().trim()

            if (nameroom.isNotEmpty() && seatQuantity.isNotEmpty()) {
                val columns = 6
                val total = seatQuantity.toInt()
                val rows = (total + columns - 1) / columns // làm tròn số hàng

                viewmodelroom.getidbynameroom(nameroom).observe(viewLifecycleOwner) { listid ->
                    if (listid.isNotEmpty()) {
                        val roomId = listid[0]

                        // ✅ kiểm tra nếu phòng đã có ghế
                        viewmodelseat.getSeatsByRoomId(roomId).observeOnce(viewLifecycleOwner) { existingSeats ->
                            if (existingSeats.isNotEmpty()) {
                                Toast.makeText(requireContext(), "Phòng này đã có ghế!", Toast.LENGTH_SHORT).show()
                                viewmodelseat.getlistnameseat().observe(viewLifecycleOwner) { listseat ->
                                    val adapter = AdapterSeat(requireContext(), listseat)
                                    binding.gridSeats.adapter = adapter
                                }
                                binding.gridSeats.visibility = View.VISIBLE
                            } else {
                                // chưa có ghế => tiến hành thêm
                                for (i in 0 until rows) {
                                    val rowChar = 'A' + i
                                    for (j in 1..columns) {
                                        val index = i * columns + j
                                        if (index > total) break
                                        val seatEntity = seat(
                                            name = "$rowChar$j",
                                            roomId = roomId,
                                            seatType = if (i <= 2) SeatType.NORMAL else SeatType.VIP,
                                            status = Status.AVAILABLE
                                        )
                                        viewmodelseat.insertseat(seatEntity)
                                    }
                                }
                                // load ghế vừa thêm để hiển thị
                                viewmodelseat.getlistnameseat().observe(viewLifecycleOwner) { listseat ->
                                    val adapter = AdapterSeat(requireContext(), listseat)
                                    binding.gridSeats.adapter = adapter
                                }
                                binding.gridSeats.visibility = View.VISIBLE
                                binding.detailseat.visibility = View.VISIBLE
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = SeatRoomServiceBinding.inflate(inflater, container, false)
        viewmodelroom = ViewModelProvider(
            requireActivity(),
            ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
        ).get(Roommodel_viewmodel::class.java)
        viewmodelseat = ViewModelProvider(requireActivity(),ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)).get(com.example.movies.admin.Viewmodel.SeatModel::class.java)
        return binding.root
    }
    fun <T> LiveData<T>.observeOnce(lifecycleOwner: LifecycleOwner, observer: Observer<T>) {
        observe(lifecycleOwner, object : Observer<T> {
            override fun onChanged(t: T) {
                observer.onChanged(t)
                removeObserver(this)
            }
        })
    }

}
