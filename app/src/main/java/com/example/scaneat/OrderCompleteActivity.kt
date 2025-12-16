package com.example.scaneat

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class OrderCompleteActivity : AppCompatActivity() {

    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_complete)

        val tvStatus = findViewById<TextView>(R.id.tv_status_order)
        val tvTimer = findViewById<TextView>(R.id.tv_timer)
        val btnCancel = findViewById<Button>(R.id.btn_cancel_order)
        val btnBack = findViewById<Button>(R.id.btn_back_menu)
        val tvDesc = findViewById<TextView>(R.id.tv_desc)

        // Tampilkan Nomor Meja
        if (KeranjangData.nomorMeja.isNotEmpty()) {
            tvStatus.text = "Pesanan ${KeranjangData.nomorMeja}\nSudah Diterima!"
        }

        // --- TIMER 2 MENIT (Dine In) ---
        // Logikanya: Kasih waktu user mikir ulang sebelum koki mulai masak
        timer = object : CountDownTimer(120000, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                val menit = millisUntilFinished / 1000 / 60
                val detik = millisUntilFinished / 1000 % 60
                tvTimer.text = "Bisa dibatalkan dalam: ${String.format("%02d:%02d", menit, detik)}"
            }

            override fun onFinish() {
                // Saat waktu habis, artinya Koki sudah mulai masak
                btnCancel.visibility = View.GONE
                tvTimer.visibility = View.GONE

                // Ubah status jadi 'Sedang Dimasak'
                tvStatus.text = "Sedang Dimasak 🍳"
                tvDesc.text = "Pesanan sudah masuk dapur dan sedang dimasak. Mohon tunggu sebentar ya!"

                Toast.makeText(applicationContext, "Pesanan masuk dapur!", Toast.LENGTH_SHORT).show()
            }
        }.start()

        // --- LOGIKA BATAL ---
        btnCancel.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Ubah Pesanan?")
                .setMessage("Pesanan ini akan dihapus dari antrian dapur. Mau pesan ulang?")
                .setPositiveButton("Ya, Batalkan") { _, _ ->

                    timer?.cancel()
                    Toast.makeText(this, "Pesanan Dibatalkan", Toast.LENGTH_SHORT).show()

                    // Balik ke Menu buat pesan ulang
                    val intent = Intent(this, MenuActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Tidak", null)
                .show()
        }

        btnBack.setOnClickListener {
            // Kalau cuma mau liat menu lagi tanpa membatalkan
            val intent = Intent(this, MenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}