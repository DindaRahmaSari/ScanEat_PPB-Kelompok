package com.example.scaneat

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class CartActivity : AppCompatActivity(), CartAdapter.CartListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // 1. Ambil Data dari Gudang
        val listPesanan = KeranjangData.listPesanan

        // 2. Siapkan Daftar Makanan (RecyclerView)
        val rvCart = findViewById<RecyclerView>(R.id.rv_cart)
        rvCart.layoutManager = LinearLayoutManager(this)

        // Pasang Adapter
        val adapter = CartAdapter(listPesanan, this)
        rvCart.adapter = adapter

        // 3. Hitung Total Harga Awal
        hitungTotal()

        // 4. Tombol Konfirmasi Pesanan
        val btnOrder = findViewById<Button>(R.id.btn_order)

        btnOrder.setOnClickListener {
            // Cek: Apakah keranjang kosong?
            if (listPesanan.isEmpty()) {
                Toast.makeText(this, "Keranjang kosong, pesan dulu yuk!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            // Kosongkan Keranjang (Reset)
            KeranjangData.listPesanan.clear()

            // Pindah ke Halaman Sukses (Centang Hijau)
            val intent = android.content.Intent(this, OrderCompleteActivity::class.java)
            startActivity(intent)

            finish()
        }
    }

    // Fungsi ini otomatis dipanggil kalau Anda klik tombol (+) (-) atau (Sampah)
    override fun onCartChanged() {
        hitungTotal()
    }

    private fun hitungTotal() {
        var total = 0
        for (item in KeranjangData.listPesanan) {
            total += (item.makanan.harga * item.quantity)
        }


        val tvTotal = findViewById<TextView>(R.id.tv_total_harga)
        tvTotal.text = "Rp $total"
    }
}