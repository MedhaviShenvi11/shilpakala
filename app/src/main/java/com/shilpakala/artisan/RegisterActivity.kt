package com.shilpakala.artisan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val fullName = findViewById<EditText>(R.id.etFullName)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword =
            findViewById<EditText>(R.id.etConfirmPassword)

        val registerBtn =
            findViewById<Button>(R.id.btnRegister)

        val loginText =
            findViewById<TextView>(R.id.tvLogin)

        // REGISTER BUTTON

        registerBtn.setOnClickListener {

            val userName =
                fullName.text.toString().trim()

            val userEmail =
                email.text.toString().trim()

            val userPassword =
                password.text.toString().trim()

            val confirmPass =
                confirmPassword.text.toString().trim()

            when {

                userName.isEmpty() -> {
                    fullName.error = "Enter Full Name"
                    fullName.requestFocus()
                }

                userEmail.isEmpty() -> {
                    email.error = "Enter Email"
                    email.requestFocus()
                }

                userPassword.isEmpty() -> {
                    password.error = "Enter Password"
                    password.requestFocus()
                }

                confirmPass.isEmpty() -> {
                    confirmPassword.error =
                        "Confirm Password"

                    confirmPassword.requestFocus()
                }

                userPassword != confirmPass -> {
                    Toast.makeText(
                        this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                else -> {

                    Toast.makeText(
                        this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT
                    ).show()

                    // GO TO LOGIN PAGE

                    startActivity(
                        Intent(
                            this,
                            LoginActivity::class.java
                        )
                    )

                    finish()
                }
            }
        }

        // LOGIN TEXT CLICK

        loginText.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }
}