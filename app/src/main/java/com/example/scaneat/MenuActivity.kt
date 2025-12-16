package com.example.scaneat

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.scaneat.Model.Makanan

class MenuActivity : AppCompatActivity() {

    private val listMakanan = arrayListOf(
        Makanan(1, "Beef Burger Premium", 45000, "Daging wagyu asli dengan keju lumer.", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=600"),
        Makanan(2, "Cappuccino Art", 28000, "Kopi arabika dengan latte art yang cantik.", "https://images.unsplash.com/photo-1572442388796-11668a67e53d?w=600"),
        Makanan(3, "Pasta Carbonara", 55000, "Creamy pasta dengan taburan beef bacon.", "https://images.unsplash.com/photo-1612874742237-6526221588e3?w=600"),
        Makanan(4, "Matcha Latte", 32000, "Teh hijau jepang asli dengan susu segar.", "https://images.unsplash.com/photo-1515823664883-91c946bb4305?w=600"),
        Makanan(5, "Croissant Butter", 22000, "Renyah di luar, lembut di dalam.", "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=600"),
        Makanan(6, "Strawberry Mojito", 25000, "Minuman soda segar dengan potongan buah.", "https://images.unsplash.com/photo-1513558161293-cdaf765ed2fd?w=600")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)


        // Ambil data dari Scan
        val dataDariScan = intent.getStringExtra("DATA_MEJA")

        // Kalau ada data scan baru, simpan ke Memori Global
        if (dataDariScan != null) {
            KeranjangData.nomorMeja = dataDariScan
        }

        // Tampilkan Meja (Mengambil dari Memori Global supaya awet)
        val tvMeja = findViewById<TextView>(R.id.tv_nomor_meja)

        if (KeranjangData.nomorMeja.isNotEmpty()) {
            tvMeja.text = "Meja: ${KeranjangData.nomorMeja}"
        } else {
            // Kalau dijalankan dari Android Studio (bukan HP), muncul ini
            tvMeja.text = "Scan Dulu!"
        }

        val rvMenu = findViewById<RecyclerView>(R.id.rv_menu)

        // Mengatur agar makanan berjejer 2 kolom (Grid)
        rvMenu.layoutManager = GridLayoutManager(this, 2)

        // Pasang Adapter
        val foodAdapter = FoodAdapter(listMakanan, this)
        rvMenu.adapter = foodAdapter

        // --- 3. TOMBOL KERANJANG MELAYANG ---
        val btnKeranjang = findViewById<CardView>(R.id.btn_lihat_keranjang)

        btnKeranjang.setOnClickListener {
            // Pindah ke CartActivity
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }
}