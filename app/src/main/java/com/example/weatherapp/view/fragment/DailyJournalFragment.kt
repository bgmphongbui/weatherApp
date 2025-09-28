package com.example.weatherapp.view.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapp.R
import com.example.weatherapp.model.note.Note
import com.example.weatherapp.viewmodel.NoteViewModel

class DailyJournalFragment : Fragment(R.layout.fragment_daily_journal) {

    @SuppressLint("ResourceType")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_daily_journal, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val btnBack = view.findViewById<ImageButton>(R.id.btn_back)
        val btnEdit = view.findViewById<ImageButton>(R.id.btn_edit)
        val btnDel = view.findViewById<ImageButton>(R.id.btn_delete)
        var currentNote: Note? = null

        val noteViewModel = ViewModelProvider(requireActivity())[NoteViewModel::class.java]

        noteViewModel.selectedNote.observe(viewLifecycleOwner) { note ->
            currentNote = note
            view.findViewById<TextView>(R.id.tv_note_title).text = note.title
            view.findViewById<TextView>(R.id.tv_note_content).text = note.content
            view.findViewById<TextView>(R.id.tv_note_date_time).text = note.dateTime
            Log.d("PhongLH15_value", "${note.title}+${note.content}+${note.dateTime}")
        }

        btnBack?.setOnClickListener {
            Toast.makeText(context, "Button Back Clicked!", Toast.LENGTH_SHORT).show()
            Log.d("PhongLH15", "da click back")
            (parentFragment as? MainFragment)?.viewPager?.currentItem = 1
            Log.d("DailyJournal", "Parent Fragment: ${parentFragment?.javaClass?.simpleName}")
        }

        btnEdit?.setOnClickListener {
            Toast.makeText(context, "Button Edit Clicked!", Toast.LENGTH_SHORT).show()
            currentNote?.let { note ->
                val dialog = EditNoteDialog(note) { updatedNote ->
                    noteViewModel.update(updatedNote)
                }
                dialog.show(childFragmentManager, "EditNoteDialog")
            }
        }
        btnDel?.setOnClickListener {
            currentNote?.let { note ->
                noteViewModel.delete(note)
                Toast.makeText(context, "Note deleted", Toast.LENGTH_SHORT).show()
                (parentFragment as? MainFragment)?.viewPager?.currentItem = 1
            }
        }
    }
}