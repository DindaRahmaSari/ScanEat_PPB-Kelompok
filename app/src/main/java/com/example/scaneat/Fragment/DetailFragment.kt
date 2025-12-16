package com.example.scaneat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.example.scaneat.Model.Makanan

class DetailFragment(private val makanan: Makanan) : BottomSheetDialogFragment() {

    private var jumlah = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.layout_detail_makanan, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val imgDetail = view.findViewById<ImageView>(R.id.img_detail)
        val tvNama = view.findViewById<TextView>(R.id.tv_detail_nama)
        val tvHarga = view.findViewById<TextView>(R.id.tv_detail_harga)
        val tvDeskripsi = view.findViewById<TextView>(R.id.tv_detail_deskripsi)
        val btnPlus = view.findViewById<ImageView>(R.id.btn_plus)
        val btnMinus = view.findViewById<ImageView>(R.id.btn_minus)
        val tvJumlah = view.findViewById<TextView>(R.id.tv_jumlah)
        val btnPesan = view.findViewById<Button>(R.id.btn_pesan)


        tvNama.text = makanan.nama
        tvHarga.text = "Rp ${makanan.harga}"
        tvDeskripsi.text = makanan.deskripsi

        Glide.with(this)
            .load(makanan.gambarUrl)
            .into(imgDetail)

        updateTombolPesan(btnPesan)


        btnPlus.setOnClickListener {
            jumlah++
            tvJumlah.text = jumlah.toString()
            updateTombolPesan(btnPesan)
        }

        btnMinus.setOnClickListener {
            if (jumlah > 1) {
                jumlah--
                tvJumlah.text = jumlah.toString()
                updateTombolPesan(btnPesan)
            }
        }


        btnPesan.setOnClickListener {

            // Bungkus data
            val itemBaru = com.example.scaneat.Model.CartItem(makanan, jumlah)

            // Simpan ke Gudang Global
            KeranjangData.tambahMakanan(itemBaru)

            // Beri notifikasi kecil (Toast)
            android.widget.Toast.makeText(
                requireContext(),
                "${makanan.nama} masuk keranjang!",
                android.widget.Toast.LENGTH_SHORT
            ).show()

            dismiss()
        }
    }

    private fun updateTombolPesan(btn: Button) {
        val totalHarga = makanan.harga * jumlah
        btn.text = "Tambah - Rp $totalHarga"
    }
}