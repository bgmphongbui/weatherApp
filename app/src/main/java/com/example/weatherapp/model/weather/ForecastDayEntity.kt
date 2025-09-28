package com.example.weatherapp.model.weather

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class ForecastDayEntity(
    @PrimaryKey val dateTime: Long,
    val tempAvg: Double,
    val minTemp: Double,
    val maxTemp: Double,
    val icon: String
)