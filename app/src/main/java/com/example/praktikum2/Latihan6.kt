package com.example.praktikum2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Latihan6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_latihan6)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val Nim = findViewById<EditText>(R.id.et_nim)
        val Nama = findViewById<EditText>(R.id.et_nama)
        val Kelas = findViewById<EditText>(R.id.et_kelas)
        val button = findViewById<Button>(R.id.bt_prosesLat6)
        val Hasil = findViewById<EditText>(R.id.tv_IdHasilLat6)

        button.setOnClickListener {
            val nimText = Nim.text.toString()
            val namaText = Nama.text.toString()
            val kelasText = Kelas.text.toString()

            val hasilText = "NIM: $nimText\nNama: $namaText\nKelas: $kelasText"

            Hasil.setText(hasilText)
        }
    }
}