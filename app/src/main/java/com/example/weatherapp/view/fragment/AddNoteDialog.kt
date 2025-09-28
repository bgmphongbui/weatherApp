package com.example.weatherapp.view.fragment

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapp.R
import com.example.weatherapp.model.note.Note
import com.example.weatherapp.viewmodel.NoteViewModel
import java.util.Calendar

class AddNoteDialog : DialogFragment() {
    private lateinit var noteViewModel: NoteViewModel

    @SuppressLint("SetTextI18n")
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.popup_add, null)
        val dialog = builder.setView(view).create()

        val edtNoteTitle = view.findViewById<EditText>(R.id.edtNoteTitle)
        val edtDate = view.findViewById<EditText>(R.id.edtDate)
        val edtNoteContent = view.findViewById<EditText>(R.id.edtNoteContent)
        val btnClose = view.findViewById<Button>(R.id.btnClose)
        val btnAdd = view.findViewById<Button>(R.id.btnAdd)

        // Lay ViewModel tu Activity Cha
        noteViewModel = ViewModelProvider(requireActivity())[NoteViewModel::class.java]

        btnClose.setOnClickListener {
            dialog.dismiss()
        }

        btnAdd.setOnClickListener {
            // Xử lý dữ liệu nhập
            val noteTitle = edtNoteTitle.text.toString()
            val date = edtDate.text.toString()
            val noteContent = edtNoteContent.text.toString()
            if (noteTitle.isNotEmpty() && noteContent.isNotEmpty()) {
                val note = Note(
                    id = 0, // Room auto-generate nếu để autoGenerate = true
                    title = noteTitle,
                    dateTime = date,
                    content = noteContent
                )

                // ✅ Insert vào DB qua ViewModel
                noteViewModel.insert(note)

                Toast.makeText(requireContext(), "Note added!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT)
                    .show()
            }
            // TODO: validate và gửi dữ liệu
        }

        // Optional: mở DatePicker khi click vào edtDate
        edtDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                requireContext(),
                { _, year, month, dayOfMonth ->
                    edtDate.setText("$dayOfMonth/${month + 1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        return dialog
    }
}
