package com.example.weatherapp.model.note

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Note(
    // can them check null cho cac truong khong phai Primary Key
    @PrimaryKey(autoGenerate = true)
    val id: Int,

    @ColumnInfo(name = "Title") val title: String,
    @ColumnInfo(name = "Date_Time") val dateTime: String,
    @ColumnInfo(name = "Content") val content: String
)