package com.example.doraapps.note

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.doraapps.databinding.FragmentNotesBinding // Pastikan import binding sesuai

class FragmentNotes : Fragment() {

    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Setup Toolbar agar muncul judulnya
        (activity as? AppCompatActivity)?.setSupportActionBar(binding.toolbar)
        // Opsional: set judul toolbar secara dinamis
        (activity as? AppCompatActivity)?.supportActionBar?.title = "Notes"

        // 2. Logika FAB sesuai modul untuk membuka NoteFormActivity
        binding.fabAddNote.setOnClickListener {
            val intent = Intent(requireContext(), NoteFormActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}