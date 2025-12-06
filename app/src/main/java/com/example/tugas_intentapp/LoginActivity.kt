package com.example.tugas_intentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.tugas_intentapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    private var registeredUsername: String? = null
    private var registeredEmail: String? = null
    private var registeredPhone: String? = null
    private var registeredPassword: String? = null

    private val registerLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                registeredUsername = data?.getStringExtra("EXTRA_USERNAME")
                registeredEmail = data?.getStringExtra("EXTRA_EMAIL")
                registeredPhone = data?.getStringExtra("EXTRA_PHONE")
                registeredPassword = data?.getStringExtra("EXTRA_PASSWORD")

                Toast.makeText(this, "Register sukses! Silakan login.", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol Login
        binding.btnLogin.setOnClickListener {
            val inputUsername = binding.edtUsername.text.toString()
            val inputPassword = binding.edtPassword.text.toString()

            if (inputUsername == registeredUsername && inputPassword == registeredPassword) {
                val intent = Intent(this, HomepageActivity::class.java).apply {
                    putExtra("EXTRA_USERNAME", registeredUsername)
                    putExtra("EXTRA_EMAIL", registeredEmail)
                    putExtra("EXTRA_PHONE", registeredPhone)
                }
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Login gagal! Cek username/password.", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol ke Register
        binding.txtRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            registerLauncher.launch(intent)
        }
    }
}
