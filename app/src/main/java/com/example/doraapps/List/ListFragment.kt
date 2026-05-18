package com.example.doraapps.List // Sesuaikan dengan package kamu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.doraapps.databinding.FragmentListBinding

class ListFragment : Fragment() {

    // Setup View Binding untuk Fragment
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Buat Data List
        val bansosList = listOf(
            BansosModel(
                "https://images.unsplash.com/photo-1593113598332-cd59a93c6134?w=400",
                "Bansos Tunai (BST)",
                "Bantuan uang tunai untuk keluarga terdampak."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1582213782179-e0d53f98f2ca?w=400",
                "Bantuan Sembako",
                "Distribusi kebutuhan pangan pokok bulanan."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1584515933487-779824d29309?w=400",
                "Bantuan Kesehatan",
                "Subsidi obat-obatan dan layanan kesehatan desa."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=400",
                "Beasiswa Pendidikan",
                "Bantuan pendidikan untuk siswa kurang mampu."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1521791136064-7986c2920216?w=400",
                "Program UMKM",
                "Modal usaha kecil untuk masyarakat desa."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1516321318423-f06f85e504b3?w=400",
                "Pelatihan Digital",
                "Pelatihan komputer dan internet gratis."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1517048676732-d65bc937f952?w=400",
                "Bantuan Lansia",
                "Dukungan kebutuhan pokok untuk warga lanjut usia."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1529156069898-49953e39b3ac?w=400",
                "Bantuan Anak Yatim",
                "Santunan pendidikan dan kebutuhan harian anak yatim."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1497486751825-1233686d5d80?w=400",
                "Program Rumah Layak",
                "Renovasi rumah tidak layak huni."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=400",
                "Bantuan Petani",
                "Pemberian pupuk dan bibit pertanian."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1464226184884-fa280b87c399?w=400",
                "Bantuan Nelayan",
                "Subsidi alat tangkap dan perlengkapan nelayan."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1522202176988-66273c2fd55f?w=400",
                "Pelatihan Kerja",
                "Program peningkatan keterampilan masyarakat."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1521737604893-d14cc237f11d?w=400",
                "Bantuan Disabilitas",
                "Bantuan fasilitas dan alat pendukung disabilitas."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1506784365847-bbad939e9335?w=400",
                "Program Gizi Anak",
                "Pemberian makanan sehat untuk balita."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1491438590914-bc09fcaaf77a?w=400",
                "Bantuan Air Bersih",
                "Penyediaan akses air bersih untuk desa."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1474631245212-32dc3c8310c6?w=400",
                "Program Sanitasi",
                "Pembangunan sanitasi dan toilet umum."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1516321497487-e288fb19713f?w=400",
                "Internet Desa",
                "Penyediaan jaringan internet masyarakat."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1513258496099-48168024aec0?w=400",
                "Bantuan Sekolah",
                "Distribusi perlengkapan sekolah gratis."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?w=400",
                "Program Posyandu",
                "Layanan kesehatan ibu dan anak rutin."
            ),
            BansosModel(
                "https://images.unsplash.com/photo-1509099836639-18ba1795216d?w=400",
                "Bantuan Darurat",
                "Bantuan cepat untuk korban bencana alam."
            )
        )

        // 2. Set Adapter (Panggil listView pakai binding)
        val adapter = BansosAdapter(requireContext(), bansosList)
        binding.listViewBansos.adapter = adapter

        // 3. Terapkan OnClick
        binding.listViewBansos.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = bansosList[position]
            Toast.makeText(requireContext(), "Kamu memilih: ${selectedItem.title}", Toast.LENGTH_SHORT).show()
        }
    }

    // Wajib di-override untuk mencegah memory leak di Fragment
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}