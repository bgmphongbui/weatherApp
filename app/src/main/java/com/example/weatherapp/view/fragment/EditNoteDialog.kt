package com.example.weatherapp.view.fragment

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.DialogFragment
import com.example.weatherapp.R
import com.example.weatherapp.model.note.Note
import java.util.Calendar

class EditNoteDialog(
    private val note: Note,
    private val onNoteUpdated: (Note) -> Unit
) : DialogFragment() {

    @SuppressLint("SetTextI18n")
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.popup_add, null) // 👈 tái sử dụng layout

        val edtNoteTitle = view.findViewById<EditText>(R.id.edtNoteTitle)
        val edtDate = view.findViewById<EditText>(R.id.edtDate)
        val edtNoteContent = view.findViewById<EditText>(R.id.edtNoteContent)
        val btnClose = view.findViewById<Button>(R.id.btnClose)
        val btnAdd = view.findViewById<Button>(R.id.btnAdd)

        // ✅ Pre-fill dữ liệu
        edtNoteTitle.setText(note.title)
        edtDate.setText(note.dateTime)
        edtNoteContent.setText(note.content)

        btnAdd.text = "Update" // 👈 đổi text để user biết

        val dialog = builder.setView(view).create()

        btnClose.setOnClickListener { dialog.dismiss() }

        btnAdd.setOnClickListener {
            val updatedNote = note.copy(
                title = edtNoteTitle.text.toString(),
                dateTime = edtDate.text.toString(),
                content = edtNoteContent.text.toString()
            )
            onNoteUpdated(updatedNote)
            dialog.dismiss()
        }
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
