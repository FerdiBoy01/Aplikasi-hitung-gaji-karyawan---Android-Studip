package com.example.kalkaryferdi // <-- GANTI INI JIKA BEDA

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
// Import MaterialCardView (PENTING)
import com.google.android.material.card.MaterialCardView

class MainMenuFerdi : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu_ferdi)

        // Inisialisasi Kartu
        val cardGaji: MaterialCardView = findViewById(R.id.cardGajiKaryawan)
        val cardPetunjuk: MaterialCardView = findViewById(R.id.cardPetunjuk)
        val cardTentang: MaterialCardView = findViewById(R.id.cardTentang)
        val cardExit: MaterialCardView = findViewById(R.id.cardExit)

        // Set Listener untuk Kartu Gaji
        cardGaji.setOnClickListener {
            val intent = Intent(this, GajiActivityFerdi::class.java)
            startActivity(intent)
        }

        // Set Listener untuk Kartu Petunjuk
        cardPetunjuk.setOnClickListener {
            val intent = Intent(this, PetunjukActivityFerdi::class.java)
            startActivity(intent)
        }

        // Set Listener untuk Kartu Tentang
        cardTentang.setOnClickListener {
            val intent = Intent(this, TentangActivityFerdi::class.java)
            startActivity(intent)
        }

        // Set Listener untuk Kartu Exit
        cardExit.setOnClickListener {
            finishAffinity()
        }
    }
}