package com.example.kalkaryferdi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.text.NumberFormat
import java.util.Locale

class GajiActivityFerdi : AppCompatActivity() {

    // Deklarasikan variabel untuk View
    private lateinit var etNik: EditText
    private lateinit var etNama: EditText
    private lateinit var etGajiPokok: EditText
    private lateinit var etTunjanganJabatan: EditText
    private lateinit var etHariKerja: EditText
    private lateinit var btnHitung: Button
    private lateinit var tvHasilMakan: TextView
    private lateinit var tvHasilTransport: TextView
    private lateinit var tvHasilGajiKotor: TextView
    private lateinit var tvHasilGajiBersih: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gaji_ferdi)

        // Inisialisasi View
        etNik = findViewById(R.id.etNik)
        etNama = findViewById(R.id.etNama)
        etGajiPokok = findViewById(R.id.etGajiPokok)
        etTunjanganJabatan = findViewById(R.id.etTunjanganJabatan)
        etHariKerja = findViewById(R.id.etHariKerja)
        btnHitung = findViewById(R.id.btnHitung)
        tvHasilMakan = findViewById(R.id.tvHasilMakan)
        tvHasilTransport = findViewById(R.id.tvHasilTransport)
        tvHasilGajiKotor = findViewById(R.id.tvHasilGajiKotor)
        tvHasilGajiBersih = findViewById(R.id.tvHasilGajiBersih)

        // Atur listener untuk tombol hitung
        btnHitung.setOnClickListener {
            hitungGaji() // Panggil fungsi hitungGaji
        }
    }

    private fun hitungGaji() {
        // Ambil input dari EditText
        val gajiPokokStr = etGajiPokok.text.toString()
        val tunjanganJabatanStr = etTunjanganJabatan.text.toString()
        val hariKerjaStr = etHariKerja.text.toString()

        // Validasi input (pastikan tidak kosong)
        if (gajiPokokStr.isEmpty() || tunjanganJabatanStr.isEmpty() || hariKerjaStr.isEmpty()) {
            Toast.makeText(this, "Harap isi semua data gaji dan hari kerja", Toast.LENGTH_SHORT).show()
            return
        }

        // Konversi ke angka (Double/Int)
        val gajiPokok = gajiPokokStr.toDoubleOrNull() ?: 0.0
        val tunjanganJabatan = tunjanganJabatanStr.toDoubleOrNull() ?: 0.0
        val hariKerja = hariKerjaStr.toIntOrNull() ?: 0

        // Perhitungan sesuai soal
        val tunjanganMakan = hariKerja * 10000.0
        val tunjanganTransport = hariKerja * 5000.0
        val gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransport
        val pajak = gajiKotor * 0.10 // Pajak 10%
        val gajiBersih = gajiKotor - pajak

        // Format angka ke format Rupiah (Opsional tapi bagus)
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)

        // Tampilkan hasil [cite: 7]
        tvHasilMakan.text = "Tunjangan Makan: ${formatRupiah.format(tunjanganMakan)}"
        tvHasilTransport.text = "Tunjangan Transportasi: ${formatRupiah.format(tunjanganTransport)}"
        tvHasilGajiKotor.text = "Gaji Kotor: ${formatRupiah.format(gajiKotor)}"
        tvHasilGajiBersih.text = "Gaji Bersih: ${formatRupiah.format(gajiBersih)}"
    }
}