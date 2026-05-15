package com.shilpakala.artisan

import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var productImage: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)

        // IMAGE VIEW

        productImage = findViewById(R.id.productImage)

        // SHOW CAPTURED IMAGE

        val bitmap = CameraActivity.capturedBitmap

        if (bitmap != null) {

            productImage.setImageBitmap(bitmap)
        }

        // EDITTEXTS

        val artisanName =
            findViewById<EditText>(R.id.etArtisanName)

        val phone =
            findViewById<EditText>(R.id.etPhone)

        val email =
            findViewById<EditText>(R.id.etEmail)

        val productType =
            findViewById<EditText>(R.id.etProductType)

        val woodType =
            findViewById<EditText>(R.id.etWoodType)

        val price =
            findViewById<EditText>(R.id.etPrice)

        // BUTTONS

        val btnSave =
            findViewById<Button>(R.id.btnSave)

        val btnShare =
            findViewById<Button>(R.id.btnShare)

        // SAVE BUTTON

        btnSave.setOnClickListener {

            val intent =
                Intent(
                    this,
                    HistoryActivity::class.java
                )

            intent.putExtra(
                "artisan",
                artisanName.text.toString()
            )

            intent.putExtra(
                "phone",
                phone.text.toString()
            )

            intent.putExtra(
                "email",
                email.text.toString()
            )

            intent.putExtra(
                "product",
                productType.text.toString()
            )

            intent.putExtra(
                "wood",
                woodType.text.toString()
            )

            intent.putExtra(
                "price",
                price.text.toString()
            )

            startActivity(intent)

            Toast.makeText(
                this,
                "Product Saved Successfully",
                Toast.LENGTH_SHORT
            ).show()
        }

        // SHARE BUTTON

        btnShare.setOnClickListener {

            val shareText =
                "✨ Shilpa-Kala Product Showcase ✨\n\n" +

                        "🛍 Product: ${productType.text}\n" +
                        "🪵 Wood Type: ${woodType.text}\n\n" +

                        "💰 Price: ₹${price.text}\n\n" +

                        "👤 Artisan Details:\n" +
                        "Name: ${artisanName.text}\n" +
                        "Phone: ${phone.text}\n" +
                        "Email: ${email.text}"

            val bitmapImage: Bitmap? =
                CameraActivity.capturedBitmap

            if (bitmapImage != null) {

                val path =
                    MediaStore.Images.Media.insertImage(
                        contentResolver,
                        bitmapImage,
                        "ShilpaKalaProduct",
                        null
                    )

                val uri = Uri.parse(path)

                val shareIntent =
                    Intent(Intent.ACTION_SEND)

                shareIntent.type = "image/*"

                shareIntent.putExtra(
                    Intent.EXTRA_STREAM,
                    uri
                )

                shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    shareText
                )

                shareIntent.setPackage(
                    "com.whatsapp"
                )

                startActivity(
                    Intent.createChooser(
                        shareIntent,
                        "Share Product"
                    )
                )

            } else {

                Toast.makeText(
                    this,
                    "No Image Found",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}