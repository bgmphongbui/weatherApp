package com.example.weatherapp.model.weather

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ForecastEntity(
    @PrimaryKey val dateTime: Long,
    val tempAvg: Double?,
    val icon: String
)