package com.shilpakala.artisan

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val historyImage = findViewById<ImageView>(R.id.historyImage)

        val tvDetails = findViewById<TextView>(R.id.tvDetails)

        // SHOW CAPTURED IMAGE

        val bitmap = CameraActivity.capturedBitmap

        if (bitmap != null) {

            historyImage.setImageBitmap(bitmap)
        }

        // GET DETAILS

        val artisan = intent.getStringExtra("artisan")
        val phone = intent.getStringExtra("phone")
        val email = intent.getStringExtra("email")
        val product = intent.getStringExtra("product")
        val wood = intent.getStringExtra("wood")
        val price = intent.getStringExtra("price")

        // SHOW DETAILS

        tvDetails.text =
            "Artisan: " + artisan + "\n\n" +
                    "Phone: " + phone + "\n\n" +
                    "Email: " + email + "\n\n" +
                    "Product: " + product + "\n\n" +
                    "Wood: " + wood + "\n\n" +
                    "Price: ₹" + price
    }
}