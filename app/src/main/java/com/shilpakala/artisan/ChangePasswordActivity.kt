package com.shilpakala.artisan

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChangePasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val etCurrentPassword =
            findViewById<EditText>(R.id.etCurrentPassword)

        val etNewPassword =
            findViewById<EditText>(R.id.etNewPassword)

        val etConfirmPassword =
            findViewById<EditText>(R.id.etConfirmPassword)

        val btnUpdate =
            findViewById<Button>(R.id.btnUpdatePassword)

        // UPDATE PASSWORD BUTTON

        btnUpdate.setOnClickListener {

            val currentPassword =
                etCurrentPassword.text.toString()

            val newPassword =
                etNewPassword.text.toString()

            val confirmPassword =
                etConfirmPassword.text.toString()

            // EMPTY CHECK

            if (currentPassword.isEmpty() ||
                newPassword.isEmpty() ||
                confirmPassword.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            }

            // PASSWORD MATCH CHECK

            else if (newPassword != confirmPassword) {

                Toast.makeText(
                    this,
                    "Passwords do not match",
                    Toast.LENGTH_SHORT
                ).show()

            }

            else {

                // SAVE PASSWORD

                val sharedPref =
                    getSharedPreferences("UserData", MODE_PRIVATE)

                val editor = sharedPref.edit()

                editor.putString("password", newPassword)

                editor.apply()

                Toast.makeText(
                    this,
                    "Password Updated Successfully",
                    Toast.LENGTH_LONG
                ).show()

                finish()
            }
        }
    }
}