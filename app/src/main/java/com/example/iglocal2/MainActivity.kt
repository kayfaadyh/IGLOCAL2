package com.example.iglocal2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Variabel komponen UI
    private lateinit var txtStudentName: TextView
    private lateinit var txtBio: TextView
    private lateinit var txtUsername: TextView

    // Register ActivityResultLauncher untuk menangkap data kembalian dari activity_edit_profile
    private val editProfileLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val updatedName = data?.getStringExtra(activity_edit_profile.EXTRA_NAME)
            val updatedBio = data?.getStringExtra(activity_edit_profile.EXTRA_BIO)

            if (!updatedName.isNullOrEmpty()) {
                txtStudentName.text = updatedName
            }
            if (!updatedBio.isNullOrEmpty()) {
                txtBio.text = updatedBio
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi View
        txtStudentName = findViewById(R.id.txt_student_name)
        txtBio = findViewById(R.id.txt_bio)
        txtUsername = findViewById(R.id.txt_username)

        //Buka halaman Edit Profile (Nama & Bio)
        val btnEditProfile = findViewById<Button>(R.id.btn_edit_profile)
        btnEditProfile.setOnClickListener {
            openEditProfile()
        }

        //Buka Detail Foto (Menampilkan Foto Profil & Nama Akun)
        val cardProfile = findViewById<CardView>(R.id.card_profile)
        val imgProfile = findViewById<ImageView>(R.id.img_profile)

        val profileClickListener = {
            openPhotoDetail(R.drawable.profile)
        }
        cardProfile.setOnClickListener { profileClickListener() }
        imgProfile.setOnClickListener { profileClickListener() }

        // Buka Detail Foto (Menampilkan Foto Postingan & Nama Akun)
        setupPhotoClickListeners()
    }

    // Fungsi untuk membuka halaman Edit Profile
    private fun openEditProfile() {
        val intent = Intent(this, activity_edit_profile::class.java).apply {
            putExtra(activity_edit_profile.EXTRA_NAME, txtStudentName.text.toString())
            putExtra(activity_edit_profile.EXTRA_BIO, txtBio.text.toString())
        }
        editProfileLauncher.launch(intent)
    }

    // Fungsi untuk memasang listener klik pada 6 foto postingan
    private fun setupPhotoClickListeners() {
        val photos = listOf(
            Pair(findViewById<ImageView>(R.id.img_foto1), R.drawable.foto1),
            Pair(findViewById<ImageView>(R.id.img_foto2), R.drawable.foto2),
            Pair(findViewById<ImageView>(R.id.img_foto3), R.drawable.foto3),
            Pair(findViewById<ImageView>(R.id.img_foto4), R.drawable.foto4),
            Pair(findViewById<ImageView>(R.id.img_foto5), R.drawable.foto5),
            Pair(findViewById<ImageView>(R.id.img_foto6), R.drawable.foto6)
        )

        for ((imageView, drawableRes) in photos) {
            imageView?.setOnClickListener {
                openPhotoDetail(drawableRes)
            }
        }
    }

    // Fungsi untuk membuka halaman Detail Photo (menampilkan foto + nama akun)
    private fun openPhotoDetail(drawableRes: Int) {
        val intent = Intent(this, activity_detail_photo::class.java).apply {
            putExtra(activity_detail_photo.EXTRA_IMAGE_RES, drawableRes)
            putExtra(activity_detail_photo.EXTRA_USERNAME, txtUsername.text.toString())
        }
        startActivity(intent)
    }
}