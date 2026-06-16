package com.example.doraapps.note

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.doraapps.database.AppDatabase
import com.example.doraapps.database.NoteEntity
import com.example.doraapps.databinding.FragmentNoteBinding

class NoteFragment : Fragment() {

    private var _binding: FragmentNoteBinding? = null
    private val binding get() = _binding!!
    private lateinit var noteAdapter: NoteAdapter
    private lateinit var db: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())
        setupRecyclerView()
        loadNotesData()

        binding.btnSaveNote.setOnClickListener {
            val title = binding.etNoteTitle.text.toString().trim()
            val content = binding.etNoteContent.text.toString().trim()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                val newNote = NoteEntity(title = title, content = content)
                db.noteDao().insertNote(newNote)
                
                binding.etNoteTitle.text?.clear()
                binding.etNoteContent.text?.clear()
                
                Toast.makeText(requireContext(), "Catatan disimpan", Toast.LENGTH_SHORT).show()
                loadNotesData()
            } else {
                Toast.makeText(requireContext(), "Judul dan isi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter(emptyList()) { note ->
            showDeleteDialog(note)
        }
        
        binding.rvNotes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = noteAdapter
            isNestedScrollingEnabled = false
        }
    }

    private fun showDeleteDialog(note: NoteEntity) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Catatan")
            .setMessage("Apakah Anda yakin ingin menghapus catatan ini?")
            .setPositiveButton("Hapus") { _, _ ->
                db.noteDao().deleteNote(note)
                loadNotesData()
                Toast.makeText(requireContext(), "Catatan dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun loadNotesData() {
        val data = db.noteDao().getAllNotes()
        noteAdapter.updateData(data)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}