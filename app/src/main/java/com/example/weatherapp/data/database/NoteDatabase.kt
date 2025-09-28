package com.example.weatherapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.weatherapp.model.note.Note

private const val Database_version = 2
private const val Database_name = "note.db"

@Database(
    entities = [Note::class],
    version = Database_version,
)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDAO

    companion object {
        /*
        @Volatile dam bao khi mot thread thay doi gia tri t
         */
        @Volatile
        private var instance: NoteDatabase? = null

        operator fun invoke(context: Context): NoteDatabase {
            return instance ?: synchronized(this) {
                buildDatabase(context).also { instance = it }
            }
        }

        // Build database và thêm migration
        private fun buildDatabase(context: Context): NoteDatabase =
            Room.databaseBuilder(context, NoteDatabase::class.java, Database_name)
                .fallbackToDestructiveMigration(true)  // Thêm migration vào đây
                .build()
    }
}
