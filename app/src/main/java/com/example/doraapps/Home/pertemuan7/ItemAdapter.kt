package com.example.doraapps.Home.pertemuan7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.doraapps.databinding.ItemListBinding

data class BansosItem(val nama: String, val jenisBantuan: String, val imageUrl: String, val status: String)

class ItemAdapter(private val list: List<BansosItem>) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.tvTitle.text = item.nama
        holder.binding.tvDesc.text = "Jenis: ${item.jenisBantuan}"
        holder.binding.tvStatus.text = item.status

        Glide.with(holder.itemView.context)
            .load(item.imageUrl)
            .into(holder.binding.imgItem)
    }

    override fun getItemCount(): Int = list.size
}
