package com.example.movies.Activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.movies.R
import com.example.movies.databinding.ActivityForegetPasswordBinding
import com.google.firebase.auth.FirebaseAuth

class ForegetPassword : AppCompatActivity() {
    private lateinit var auth: com.google.firebase.auth.FirebaseAuth
    private lateinit var binding: ActivityForegetPasswordBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityForegetPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = FirebaseAuth.getInstance()
        binding.sendpassword.setOnClickListener {
            sendpassword()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun sendpassword(){
        val email = binding.acountForget.text.toString()
        if(email.isEmpty()){
            android.widget.Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", android.widget.Toast.LENGTH_SHORT).show()
        }
        else{
            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener { task->
                    if(task.isSuccessful){
                        android.widget.Toast.makeText(this, "Vui lòng kiểm tra email để đặt lại mật khẩu", android.widget.Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    else{
                        android.widget.Toast.makeText(this, task.exception?.message, android.widget.Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}