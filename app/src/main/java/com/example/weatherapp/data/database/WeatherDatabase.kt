package com.example.weatherapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.weatherapp.model.weather.CurrentWeatherEntity
import com.example.weatherapp.model.weather.DailyEntity
import com.example.weatherapp.model.weather.HourlyEntity


private const val database_version = 1
private const val database_name = "weather.db"

@Database(
    entities = [
        CurrentWeatherEntity::class,
        HourlyEntity::class,
        DailyEntity::class
    ],
    version = database_version
)

abstract class WeatherDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao

    companion object {
        @Volatile
        private var instance: WeatherDatabase? = null

        operator fun invoke(context: Context): WeatherDatabase {
            return instance ?: synchronized(this) {
                buildDatabase(context).also { instance = it }
            }
        }

        private fun buildDatabase(context: Context): WeatherDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                WeatherDatabase::class.java,
                database_name
            ).fallbackToDestructiveMigration().build()
    }
}
