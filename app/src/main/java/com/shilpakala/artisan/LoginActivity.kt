package com.shilpakala.artisan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val email =
            findViewById<EditText>(R.id.etEmail)

        val password =
            findViewById<EditText>(R.id.etPassword)

        val loginBtn =
            findViewById<Button>(R.id.btnLogin)

        val registerText =
            findViewById<TextView>(R.id.tvRegister)

        loginBtn.setOnClickListener {

            val userEmail =
                email.text.toString().trim()

            val userPassword =
                password.text.toString().trim()

            if (userEmail.isEmpty()) {

                email.error = "Enter Email"

            } else if (userPassword.isEmpty()) {

                password.error = "Enter Password"

            } else {

                Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(
                    Intent(
                        this,
                        HomeActivity::class.java
                    )
                )

                finish()
            }
        }

        registerText.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }
    }
}