package com.shilpakala.artisan

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {

    private lateinit var profileImage: ImageView
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnSave: Button

    private var imageUri: Uri? = null

    companion object {
        private const val IMAGE_PICK_CODE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        profileImage = findViewById(R.id.profileImage)
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        btnSave = findViewById(R.id.btnSaveProfile)

        // LOAD SAVED DATA

        val sharedPref = getSharedPreferences("UserProfile", MODE_PRIVATE)

        etName.setText(sharedPref.getString("name", ""))
        etEmail.setText(sharedPref.getString("email", ""))
        etPhone.setText(sharedPref.getString("phone", ""))

        val savedImage = sharedPref.getString("image", "")

        if (!savedImage.isNullOrEmpty()) {

            imageUri = Uri.parse(savedImage)
            profileImage.setImageURI(imageUri)
        }

        // IMAGE CLICK

        profileImage.setOnClickListener {

            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"

            startActivityForResult(intent, IMAGE_PICK_CODE)
        }

        // SAVE BUTTON

        btnSave.setOnClickListener {

            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val phone = etPhone.text.toString()

            val editor = sharedPref.edit()

            editor.putString("name", name)
            editor.putString("email", email)
            editor.putString("phone", phone)

            if (imageUri != null) {
                editor.putString("image", imageUri.toString())
            }

            editor.apply()

            Toast.makeText(
                this,
                "Profile Updated Successfully",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }

    // IMAGE RESULT

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == IMAGE_PICK_CODE &&
            resultCode == Activity.RESULT_OK &&
            data != null
        ) {

            imageUri = data.data

            profileImage.setImageURI(imageUri)
        }
    }
}