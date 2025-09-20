package com.example.movies.Activity

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.movies.R
import com.example.movies.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class Login : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        auth = FirebaseAuth.getInstance()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        auth = FirebaseAuth.getInstance()

        binding.signIn.setOnClickListener {
            signupaccount()
        }
        binding.signUp.setOnClickListener {
            startActivity(android.content.Intent(this, SignUp::class.java))
        }
        binding.forgotPassword.setOnClickListener {
            startActivity(android.content.Intent(this, ForegetPassword::class.java))
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun signupaccount(){
        val user = binding.acount.text.toString()
        val password = binding.password.text.toString()
        val customer = binding.radioButtonUser.isChecked
        val admin = binding.radioButtonAdmin.isChecked
        if (user.isEmpty() || password.isEmpty() || customer!=true && admin!=true ){
            Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show()
        }
        else{
            if(customer==true){
                auth.signInWithEmailAndPassword(user,password)
                    .addOnCompleteListener {
                            task->
                        if(task.isSuccessful){
                            val user = auth.currentUser
                            user?.reload()?.addOnCompleteListener {it->
                                if(it.isSuccessful){
                                    if(user.isEmailVerified){
                                        val intent = android.content.Intent(this, AppMain::class.java)
                                        startActivity(intent)
                                        finish()
                                    }
                                    else{
                                        Toast.makeText(this, "Bạn cần vào email ${user.email} để xác thực !", Toast.LENGTH_SHORT).show()
                                    }
                                }
                                else{
                                    Toast.makeText(this, it.exception?.message, Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                        else{
                            Toast.makeText(this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show()
                        }
            }

                }
            else{
                if(user.equals("admin") && password.equals("admin")){
                    val intent = android.content.Intent(this, com.example.movies.admin.Activity.MainApp::class.java)
                    startActivity(intent)
                    finish()
                }
                else{
                    Toast.makeText(this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show()
                }
                Toast.makeText(this, "Vui lòng chọn lại quyền truy cập", Toast.LENGTH_SHORT).show()
            }
        }

    }
}