package com.example.weatherapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.database.NoteDatabase
import com.example.weatherapp.model.note.Note
import com.example.weatherapp.repository.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: NoteRepository
    val notes: LiveData<List<Note>>

    init {
        val noteDao = NoteDatabase.invoke(application).noteDao()
        repository = NoteRepository(noteDao)
        notes = repository.allNote
    }

    private val _selectedNote = MutableLiveData<Note>()
    val selectedNote: LiveData<Note> = _selectedNote

    fun selectNote(note: Note) {
        _selectedNote.value = note
    }


    fun insert(note: Note) = viewModelScope.launch { repository.insert(note) }
    fun update(note: Note) = viewModelScope.launch {
        repository.update(note)
        _selectedNote.postValue(note)
    }

    fun delete(note: Note) = viewModelScope.launch { repository.delete(note) }
}