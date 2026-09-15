package com.example.iglocal2

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class activity_detail_photo : AppCompatActivity() {

    // Cukup 1 companion object di sini, jangan buat lagi di bawah
    companion object {
        const val EXTRA_IMAGE_RES = "extra_image_res"
        const val EXTRA_USERNAME = "extra_username"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail_photo)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imgDetail = findViewById<ImageView>(R.id.img_detail)
        val txtUsername = findViewById<TextView>(R.id.txt_detail_username)

        val imageResId = intent.getIntExtra(EXTRA_IMAGE_RES, 0)
        val username = intent.getStringExtra(EXTRA_USERNAME)

        if (imageResId != 0) {
            imgDetail.setImageResource(imageResId)
        }
        txtUsername.text = username
    }
}