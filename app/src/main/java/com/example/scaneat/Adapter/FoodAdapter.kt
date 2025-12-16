package com.example.scaneat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.scaneat.Model.Makanan


class FoodAdapter(
    private val listFood: ArrayList<Makanan>,
    private val activityContext: FragmentActivity
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val makanan = listFood[position]

        holder.tvName.text = makanan.nama
        holder.tvPrice.text = "Rp ${makanan.harga}"
        holder.tvDesc.text = makanan.deskripsi

        // Menampilkan Gambar
        Glide.with(holder.itemView.context)
            .load(makanan.gambarUrl)
            .into(holder.imgFood)

        // LOGIKA KLIK (BUKA BOTTOM SHEET)
        holder.itemView.setOnClickListener {
            // Membuka DetailFragment
            val detailFragment = DetailFragment(makanan)


            detailFragment.show(activityContext.supportFragmentManager, "DetailMakanan")
        }
    }

    override fun getItemCount(): Int {
        return listFood.size
    }

    class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFood: ImageView = itemView.findViewById(R.id.img_food)
        val tvName: TextView = itemView.findViewById(R.id.tv_name)
        val tvPrice: TextView = itemView.findViewById(R.id.tv_price)
        val tvDesc: TextView = itemView.findViewById(R.id.tv_description)
    }
}