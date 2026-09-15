package com.example.iglocal2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class activity_edit_profile : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_BIO = "extra_bio"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtName = findViewById<EditText>(R.id.edt_name)
        val edtBio = findViewById<EditText>(R.id.edt_bio)
        val btnSave = findViewById<Button>(R.id.btn_save)

        // Ambil data yang dikirim dari MainActivity
        val currentName = intent.getStringExtra(EXTRA_NAME)
        val currentBio = intent.getStringExtra(EXTRA_BIO)

        edtName.setText(currentName)
        edtBio.setText(currentBio)

        btnSave.setOnClickListener {
            val updatedName = edtName.text.toString()
            val updatedBio = edtBio.text.toString()

            val resultIntent = Intent().apply {
                putExtra(EXTRA_NAME, updatedName)
                putExtra(EXTRA_BIO, updatedBio)
            }
            setResult(Activity.RESULT_OK, resultIntent) //// Menetapakan hasil OK
            finish() // Menutup Activity untuk kembali ke MainActivity
        }
    }

}