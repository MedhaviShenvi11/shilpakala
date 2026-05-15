package com.shilpakala.artisan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val btnEditProfile = findViewById<Button>(R.id.btnEditProfile)
        val btnChangePassword = findViewById<Button>(R.id.btnChangePassword)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val switchNotification =
            findViewById<Switch>(R.id.switchNotification)

        val switchDarkMode =
            findViewById<Switch>(R.id.switchDarkMode)

        val tvPrivacy =
            findViewById<TextView>(R.id.tvPrivacy)

        // EDIT PROFILE

        btnEditProfile.setOnClickListener {

            val intent =
                Intent(this, EditProfileActivity::class.java)

            startActivity(intent)
        }

        // CHANGE PASSWORD

        btnChangePassword.setOnClickListener {

            val intent =
                Intent(this, ChangePasswordActivity::class.java)

            startActivity(intent)
        }

        // NOTIFICATIONS

        switchNotification.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {

                Toast.makeText(
                    this,
                    "Notifications Enabled",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    this,
                    "Notifications Disabled",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // DARK MODE

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {

                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
                )

            } else {

                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
                )
            }
        }

        // PRIVACY POLICY

        tvPrivacy.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com")
            )

            startActivity(intent)
        }

        // LOGOUT

        btnLogout.setOnClickListener {

            Toast.makeText(
                this,
                "Logged Out",
                Toast.LENGTH_SHORT
            ).show()

            val intent =
                Intent(this,LoginActivity
                ::class.java)

            startActivity(intent)

            finish()
        }
    }
}