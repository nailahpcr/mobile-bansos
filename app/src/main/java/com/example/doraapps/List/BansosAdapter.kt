package com.example.doraapps.List

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.doraapps.R
import com.example.doraapps.database.BansosEntity

class BansosAdapter(
    private var dataList: List<BansosEntity>,
    private val onDeleteClick: (BansosEntity) -> Unit
) : RecyclerView.Adapter<BansosAdapter.BansosViewHolder>() {

    class BansosViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivBansosImage: ImageView = view.findViewById(R.id.ivBansosImage)
        val tvBansosTitle: TextView = view.findViewById(R.id.tvBansosTitle)
        val tvBansosDesc: TextView = view.findViewById(R.id.tvBansosDesc)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDeleteBansos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BansosViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_bansos, parent, false)
        return BansosViewHolder(view)
    }

    override fun onBindViewHolder(holder: BansosViewHolder, position: Int) {
        val currentItem = dataList[position]

        holder.tvBansosTitle.text = currentItem.title
        holder.tvBansosDesc.text = currentItem.description

        Glide.with(holder.itemView.context)
            .load(currentItem.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(holder.ivBansosImage)

        holder.btnDelete.setOnClickListener {
            onDeleteClick(currentItem)
        }
    }

    override fun getItemCount(): Int = dataList.size

    fun updateData(newList: List<BansosEntity>) {
        this.dataList = newList
        notifyDataSetChanged()
    }
}