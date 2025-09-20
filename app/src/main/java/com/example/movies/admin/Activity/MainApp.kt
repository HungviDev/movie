package com.example.movies.admin.Activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.movies.R
import com.example.movies.admin.Fragment.Movie
import com.example.movies.admin.Fragment.Service
import com.example.movies.databinding.ActivityMainAppBinding

class MainApp : AppCompatActivity(){

    private lateinit var binding: ActivityMainAppBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Gán fragment mặc định khi mở app
        replacefragment(Movie(), addToBackStack = false)

        // Lắng nghe chọn item trên BottomNavigation
        binding.bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.movies_nav -> {
                    if (getCurrentFragment() !is Movie) {
                        replacefragment(Movie(), addToBackStack = false)
                    }
                    true
                }
                R.id.service_nav -> {
                    if (getCurrentFragment() !is Service) {
                        replacefragment(Service(), addToBackStack = false)
                    }
                    true
                }
                else -> false
            }
        }

        // Đồng bộ icon navigation khi back stack thay đổi
        supportFragmentManager.addOnBackStackChangedListener {
            when (getCurrentFragment()) {
                is Movie -> binding.bottomNavigationView.selectedItemId = R.id.movies_nav
                is Service -> binding.bottomNavigationView.selectedItemId = R.id.service_nav
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    public fun replacefragment(fragment: androidx.fragment.app.Fragment, addToBackStack: Boolean) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.container_fragment, fragment)
        if (addToBackStack) {
            transaction.addToBackStack(null)
        }
        transaction.commit()
    }

    private fun getCurrentFragment(): androidx.fragment.app.Fragment? {
        return supportFragmentManager.findFragmentById(R.id.container_fragment)
    }

}
