package com.example.gramavaxi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gramavaxi.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            binding.tvStatus.text = "Animal Registered Successfully!"
        }

        binding.btnAlert.setOnClickListener {
            binding.tvStatus.text = "Vaccination Camp Tomorrow at Temple Square"
        }
    }
}