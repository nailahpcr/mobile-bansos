package com.example.doraapps.aduan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.doraapps.R
import com.example.doraapps.database.AduanEntity
import java.text.SimpleDateFormat
import java.util.*

class AduanAdapter(
    private var aduanList: List<AduanEntity>,
    private val onDeleteClick: (AduanEntity) -> Unit
) : RecyclerView.Adapter<AduanAdapter.AduanViewHolder>() {

    class AduanViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSubject: TextView = view.findViewById(R.id.tvAduanSubject)
        val tvDate: TextView = view.findViewById(R.id.tvAduanDate)
        val tvMessage: TextView = view.findViewById(R.id.tvAduanMessage)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDeleteAduan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AduanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_aduan, parent, false)
        return AduanViewHolder(view)
    }

    override fun onBindViewHolder(holder: AduanViewHolder, position: Int) {
        val aduan = aduanList[position]
        holder.tvSubject.text = aduan.subject
        holder.tvMessage.text = aduan.message
        
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        holder.tvDate.text = sdf.format(Date(aduan.timestamp))

        holder.btnDelete.setOnClickListener {
            onDeleteClick(aduan)
        }
    }

    override fun getItemCount(): Int = aduanList.size

    fun updateData(newList: List<AduanEntity>) {
        this.aduanList = newList
        notifyDataSetChanged()
    }
}