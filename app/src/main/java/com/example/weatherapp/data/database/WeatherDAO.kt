package com.example.weatherapp.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherapp.model.weather.CurrentWeatherEntity
import com.example.weatherapp.model.weather.DailyEntity
import com.example.weatherapp.model.weather.HourlyEntity

@Dao
interface WeatherDao {

    // CURRENT
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCurrent(current: CurrentWeatherEntity)

    @Query("DELETE FROM CurrentWeatherEntity")
    suspend fun clearCurrent()

    @Query("SELECT * FROM CurrentWeatherEntity LIMIT 1")
    suspend fun getCurrent(): CurrentWeatherEntity?

    // HOURLY
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHourly(hourlyList: List<HourlyEntity>)

    @Query("DELETE FROM hourly_forecast")
    suspend fun clearHourly()

    @Query("SELECT * FROM hourly_forecast ORDER BY dateTimeEpoch ASC")
    suspend fun getHourly(): List<HourlyEntity>

    // DAILY
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDaily(dailyList: List<DailyEntity>)

    @Query("DELETE FROM daily_forecast")
    suspend fun clearDaily()

    @Query("SELECT * FROM daily_forecast ORDER BY dateEpoch ASC")
    suspend fun getDaily(): List<DailyEntity>
}


