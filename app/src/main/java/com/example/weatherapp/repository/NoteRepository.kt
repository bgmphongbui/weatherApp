package com.example.weatherapp.repository

import androidx.lifecycle.LiveData
import com.example.weatherapp.data.database.NoteDAO
import com.example.weatherapp.model.note.Note

/*
Xu ly du lieu giua local database and ui
 */
class NoteRepository(private val noteDAO: NoteDAO) {
    val allNote: LiveData<List<Note>> = noteDAO.getAll()
    suspend fun insert(note:Note) = noteDAO.insertNote(note)
    suspend fun update(note: Note) = noteDAO.updateNote(note)
    suspend fun  delete(note: Note) = noteDAO.delete(note)

}