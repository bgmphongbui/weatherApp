package com.example.weatherapp.model.weather

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hourly_forecast")
data class HourlyEntity(
    @PrimaryKey val dateTimeEpoch: Long, // epoch theo giờ
    val temp: Double,
    val icon: String
)
