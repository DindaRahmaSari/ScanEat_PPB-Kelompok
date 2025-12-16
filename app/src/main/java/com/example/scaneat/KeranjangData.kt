package com.example.scaneat

import com.example.scaneat.Model.CartItem

object KeranjangData {
    val listPesanan = ArrayList<CartItem>()

    // Default-nya kita isi kosong dulu
    var nomorMeja: String = ""

    fun tambahMakanan(itemBaru: CartItem) {
        val itemAda = listPesanan.find { it.makanan.id == itemBaru.makanan.id }
        if (itemAda != null) {
            itemAda.quantity += itemBaru.quantity
        } else {
            listPesanan.add(itemBaru)
        }
    }
}