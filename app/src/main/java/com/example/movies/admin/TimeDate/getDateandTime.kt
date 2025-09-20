package com.example.movies.admin.TimeDate
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.timepicker.MaterialTimePicker
import kotlinx.coroutines.selects.select
import java.util.Calendar

class GetDateAndTime(private val fragment: FragmentManager,private val context: Context)  {
    fun getDate(onDateSelect: (String) -> Unit) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select date")
            .build()

        datePicker.addOnPositiveButtonClickListener { selection ->
            val calendar = Calendar.getInstance().apply {
                timeInMillis = selection
            }
            val day = calendar.get(Calendar.DAY_OF_MONTH)
            val month = calendar.get(Calendar.MONTH) + 1
            val year = calendar.get(Calendar.YEAR)

            val selectedDate = "$day/$month/$year"
            onDateSelect(selectedDate) // callback trả kết quả ra ngoài
        }
        datePicker.addOnNegativeButtonClickListener {
            Toast.makeText(context, "Bạn đã hủy chọn ngày", Toast.LENGTH_SHORT).show()
        }
        datePicker.addOnCancelListener {
            Toast.makeText(context, "Bạn đã hủy chọn ngày", Toast.LENGTH_SHORT).show()
        }
        datePicker.show(fragment, "DATE_PICKER")
    }
    fun getTime(onTimeSelect: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        val currentHour = calendar.get(Calendar.HOUR_OF_DAY)   // giờ hiện tại (0–23)
        val currentMinute = calendar.get(Calendar.MINUTE)      // phút hiện tại
        val picker = com.google.android.material.timepicker.MaterialTimePicker.Builder()
            .setTimeFormat(com.google.android.material.timepicker.TimeFormat.CLOCK_24H) // hoặc CLOCK_12H
            .setHour(currentHour)   // giờ mặc định
            .setMinute(currentMinute)  // phút mặc định
            .setTitleText("Select time")
            .build()
        picker.addOnPositiveButtonClickListener {
            val selectedHour = picker.hour
            val selectedMinute = picker.minute
            val selectedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
            onTimeSelect(selectedTime)
        }

        picker.addOnNegativeButtonClickListener {
            Toast.makeText(context, "Bạn đã hủy chọn giờ", Toast.LENGTH_SHORT).show()
        }
        picker.addOnCancelListener {
            Toast.makeText(context, "Bạn đã hủy chọn giờ", Toast.LENGTH_SHORT).show()
        }
        picker.show(fragment, "TIME_PICKER")
    }

}
