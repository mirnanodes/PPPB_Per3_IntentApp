package com.example.tugas_intentapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tugas_intentapp.databinding.ActivityHomepageBinding

class HomepageActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomepageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomepageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val username = intent.getStringExtra("EXTRA_USERNAME")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val phone = intent.getStringExtra("EXTRA_PHONE")

        binding.txtWelcome.text = "Welcome $username"
        binding.txtEmail.text = "Your email ($email) has been activated"
        binding.txtPhone.text = "Your phone ($phone) has been registered"
    }
}
