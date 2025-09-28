package com.example.weatherapp.model.weather

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_forecast")
data class DailyEntity(
    @PrimaryKey val dateEpoch: Long, // epoch theo ngày
    val avgtemp_c: Double,
    val minTemp: Double,
    val maxTemp: Double,
    val icon: String?
)
