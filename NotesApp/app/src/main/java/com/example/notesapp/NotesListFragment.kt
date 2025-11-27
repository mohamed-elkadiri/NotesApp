package com.example.notesapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.databinding.FragmentNotesListBinding

class NotesListFragment : Fragment() {

    private var _binding: FragmentNotesListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotesListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Generate fake notes
        val notes = generateFakeNotes()

        val adapter = NotesAdapter(notes) { note ->
            // Navigate to detail fragment
            val action = NotesListFragmentDirections.actionNotesListToNoteDetail(
                noteId = note.id,
                noteTitle = note.title,
                noteContent = note.content
            )
            findNavController().navigate(action)
        }

        binding.recyclerViewNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewNotes.adapter = adapter
    }

    private fun generateFakeNotes(): List<Note> {
        return (1..20).map { index ->
            Note(
                id = index,
                title = getString(R.string.sample_note_title, index),
                content = getString(R.string.sample_note_content, index)
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

