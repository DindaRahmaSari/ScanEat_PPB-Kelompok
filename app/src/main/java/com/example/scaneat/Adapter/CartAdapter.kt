package com.example.scaneat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.scaneat.Model.CartItem

// Tambahkan parameter 'listener' agar bisa lapor ke Activity kalau ada perubahan
class CartAdapter(
    private val listCart: ArrayList<CartItem>,
    private val listener: CartListener // Interface buatan kita di bawah
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    // Interface untuk komunikasi ke Activity
    interface CartListener {
        fun onCartChanged() // Fungsi: "Hei Activity, hitung ulang dong!"
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = listCart[position]

        holder.tvNama.text = item.makanan.nama
        holder.tvQty.text = item.quantity.toString()

        // Update Subtotal (Harga x Qty)
        val subtotal = item.makanan.harga * item.quantity
        holder.tvHarga.text = "Rp $subtotal"

        Glide.with(holder.itemView.context)
            .load(item.makanan.gambarUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .into(holder.imgCart)

        // 1. Tombol TAMBAH (+)
        holder.btnPlus.setOnClickListener {
            item.quantity++
            notifyDataSetChanged() // Refresh tampilan
            listener.onCartChanged() // Lapor ke Activity hitung total
        }

        // 2. Tombol KURANG (-)
        holder.btnMin.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                notifyDataSetChanged()
                listener.onCartChanged()
            }
        }

        // 3. Tombol HAPUS (Sampah)
        holder.btnDelete.setOnClickListener {
            // Hapus dari data asli
            KeranjangData.listPesanan.remove(item)
            notifyDataSetChanged() // Refresh tampilan list
            listener.onCartChanged() // Lapor ke Activity hitung total
        }
    }

    override fun getItemCount(): Int {
        return listCart.size
    }

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgCart: ImageView = itemView.findViewById(R.id.img_cart)
        val tvNama: TextView = itemView.findViewById(R.id.tv_cart_nama)
        val tvHarga: TextView = itemView.findViewById(R.id.tv_cart_harga)
        val tvQty: TextView = itemView.findViewById(R.id.tv_cart_qty)

        // Tombol-tombol baru
        val btnPlus: ImageView = itemView.findViewById(R.id.btn_plus_cart)
        val btnMin: ImageView = itemView.findViewById(R.id.btn_min_cart)
        val btnDelete: ImageView = itemView.findViewById(R.id.btn_delete)
    }
}