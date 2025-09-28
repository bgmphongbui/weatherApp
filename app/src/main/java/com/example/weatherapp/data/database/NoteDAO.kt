package com.example.weatherapp.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.weatherapp.model.note.Note

@Dao
interface NoteDAO {
    // cac param truyen vao deu phai ton tai nen khong can check null
    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE) // nếu user đã tồn tại thì replace.
    suspend fun insertNote(notes: Note) //vararg có thể truyền một hay nhiều User

    @Update
    suspend fun updateNote(vararg notes: Note)

    @Delete
    suspend fun delete(note: Note)


    @Query("SELECT * FROM note ORDER BY id DESC")
    fun getAll(): LiveData<List<Note>>

}