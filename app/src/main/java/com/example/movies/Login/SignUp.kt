package com.example.movies.Activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.movies.R
import com.example.movies.databinding.ActivitySignUpBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth

class SignUp : AppCompatActivity() {
    private lateinit var auth: com.google.firebase.auth.FirebaseAuth
    private lateinit var binding: ActivitySignUpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = FirebaseAuth.getInstance()
        binding.signUp.setOnClickListener {
            createaccount()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun createaccount(){
        val user = binding.acountSignup.text.toString()
        val password = binding.passwordSignup.text.toString()
        val confirm = binding.passwordagainSignup.text.toString()
        if(user.isEmpty() || password.isEmpty() || confirm.isEmpty()){
            android.widget.Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", android.widget.Toast.LENGTH_SHORT).show()
        }
        else{
            if(password!=confirm){
                android.widget.Toast.makeText(this, "Mật khẩu không khớp", android.widget.Toast.LENGTH_SHORT).show()
            }
            else{
                auth.createUserWithEmailAndPassword(user,password)
                    .addOnCompleteListener { task->
                        if(task.isSuccessful){
                            val user = auth.currentUser
                            user?.sendEmailVerification()?.addOnCompleteListener {
                                if(it.isSuccessful){
                                    android.widget.Toast.makeText(this, "Đăng ký thành công, vui lòng kiểm tra email để xác nhận", android.widget.Toast.LENGTH_SHORT).show()
                                    finish()
                                }
                                else{
                                    android.widget.Toast.makeText(this, it.exception?.message, android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                        else{
                            android.widget.Toast.makeText(this, task.exception?.message, android.widget.Toast.LENGTH_SHORT).show()
                        }
                    }
            }
        }
    }
}