package com.example.doraapps.aduan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doraapps.database.AduanEntity
import com.example.doraapps.database.AppDatabase
import com.example.doraapps.databinding.FragmentAduanBinding

class AduanFragment : Fragment() {

    private var _binding: FragmentAduanBinding? = null
    private val binding get() = _binding!!
    private lateinit var aduanAdapter: AduanAdapter
    private lateinit var db: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAduanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())
        setupRecyclerView()
        loadAduanData()

        binding.btnSubmitAduan.setOnClickListener {
            val subject = binding.etSubject.text.toString().trim()
            val message = binding.etMessage.text.toString().trim()

            if (subject.isNotEmpty() && message.isNotEmpty()) {
                val newAduan = AduanEntity(subject = subject, message = message)
                db.aduanDao().insertAduan(newAduan)
                
                binding.etSubject.text?.clear()
                binding.etMessage.text?.clear()
                
                Toast.makeText(requireContext(), "Aduan berhasil dikirim", Toast.LENGTH_SHORT).show()
                loadAduanData()
            } else {
                Toast.makeText(requireContext(), "Harap isi semua field", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRecyclerView() {
        // Inisialisasi adapter dengan callback hapus
        aduanAdapter = AduanAdapter(emptyList()) { aduan ->
            showDeleteDialog(aduan)
        }
        
        binding.rvAduan.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = aduanAdapter
            // Karena berada di dalam NestedScrollView, kita matikan nested scrolling pada RecyclerView
            isNestedScrollingEnabled = false
        }
    }

    private fun showDeleteDialog(aduan: AduanEntity) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Aduan")
            .setMessage("Apakah Anda yakin ingin menghapus aduan ini?")
            .setPositiveButton("Hapus") { _, _ ->
                db.aduanDao().deleteAduan(aduan)
                loadAduanData()
                Toast.makeText(requireContext(), "Aduan dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun loadAduanData() {
        val data = db.aduanDao().getAllAduan()
        aduanAdapter.updateData(data)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}