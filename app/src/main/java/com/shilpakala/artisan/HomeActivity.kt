package com.shilpakala.artisan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity


class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        // SETTINGS ICON

        val imgSettings =
            findViewById<ImageView>(R.id.imgSettings)

        // CAPTURE BUTTON

        val btnCapture =
            findViewById<Button>(R.id.btnCapture)

        // HISTORY BUTTON

        val btnHistory =
            findViewById<Button>(R.id.btnHistory)

        // OPEN SETTINGS PAGE

        imgSettings.setOnClickListener {

            val intent =
                Intent(
                    this,
                    SettingsActivity::class.java
                )

            startActivity(intent)
        }

        // OPEN CAMERA PAGE

        btnCapture.setOnClickListener {

            val intent =
                Intent(
                    this,
                    CameraActivity::class.java
                )

            startActivity(intent)
        }

        // OPEN HISTORY PAGE

        btnHistory.setOnClickListener {

            val intent =
                Intent(
                    this,
                    HistoryActivity::class.java
                )

            startActivity(intent)
        }

    }
}