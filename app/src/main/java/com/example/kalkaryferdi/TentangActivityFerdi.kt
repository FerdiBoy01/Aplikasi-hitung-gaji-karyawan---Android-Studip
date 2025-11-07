package com.example.kalkaryferdi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class TentangActivityFerdi : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tentang_ferdi)

        val btnKembali: Button = findViewById(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish() // Menutup activity ini dan kembali ke menu
        }
    }
}