package com.example.weatherapp.model.weather

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CurrentWeatherEntity(
    @PrimaryKey(autoGenerate = true) val id: Int?=null,
    val dateTime: String,
    val dateTimeEpoch: Long,
    val temp: Double,
    val icon: String,
    val isDay: Int
)