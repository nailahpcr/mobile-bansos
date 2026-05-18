package com.example.doraapps.List // Sesuaikan dengan package kamu

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.bumptech.glide.Glide
import com.example.doraapps.R
import com.example.doraapps.databinding.ItemBansosBinding

class BansosAdapter(
    context: Context,
    private val dataList: List<BansosModel>
) : ArrayAdapter<BansosModel>(context, R.layout.item_bansos, dataList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding: ItemBansosBinding
        val view: View

        // Memanfaatkan pola ViewHolder bawaan binding agar list lebih mulus saat di-scroll
        if (convertView == null) {
            binding = ItemBansosBinding.inflate(LayoutInflater.from(context), parent, false)
            view = binding.root
            view.tag = binding
        } else {
            binding = convertView.tag as ItemBansosBinding
            view = convertView
        }

        val currentItem = dataList[position]

        // Langsung panggil ID dari binding, tidak perlu findViewById lagi
        binding.tvBansosTitle.text = currentItem.title
        binding.tvBansosDesc.text = currentItem.description

        // Memuat gambar menggunakan Glide
        Glide.with(context)
            .load(currentItem.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(binding.ivBansosImage)

        return view
    }
}