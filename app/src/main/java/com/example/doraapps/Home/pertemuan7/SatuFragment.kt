package com.example.doraapps.Home.pertemuan7

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doraapps.databinding.FragmentSatuBinding

class SatuFragment : Fragment() {

    private var _binding: FragmentSatuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSatuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Data Bansos Bedah Rumah
        val dataList = listOf(
            BansosItem(
                "Bapak Ahmad Subarjo",
                "Bedah Rumah Layak Huni",
                "https://images.unsplash.com/photo-1518780664697-55e3ad937233?q=80&w=400&auto=format&fit=crop",
                "Terverifikasi"
            ),
            BansosItem(
                "Ibu Siti Aminah",
                "Rehabilitasi Atap & Lantai",
                "https://images.unsplash.com/photo-1480074568708-e7b720bb3f09?q=80&w=400&auto=format&fit=crop",
                "Proses Pengerjaan"
            ),
            BansosItem(
                "Bapak Joko Widodo",
                "Pembangunan Rumah Baru",
                "https://images.unsplash.com/photo-1513584684374-8bdb7489feef?q=80&w=400&auto=format&fit=crop",
                "Selesai"
            ),
            BansosItem(
                "Ibu Ratna Sari",
                "Bantuan Sanitasi Rumah",
                "https://images.unsplash.com/photo-1500382017468-9049fed747ef?q=80&w=400&auto=format&fit=crop",
                "Terverifikasi"
            ),
            BansosItem(
                "Bapak Mulyono",
                "Bedah Rumah Subsidi",
                "https://images.unsplash.com/photo-1449844908441-8829872d2607?q=80&w=400&auto=format&fit=crop",
                "Menunggu Dana"
            )
        )

        binding.rvSatu.layoutManager = LinearLayoutManager(context)
        binding.rvSatu.adapter = ItemAdapter(dataList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}