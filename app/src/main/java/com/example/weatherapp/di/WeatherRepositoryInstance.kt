package com.example.weatherapp.di

import android.content.Context
import com.example.weatherapp.data.database.WeatherDatabase
import com.example.weatherapp.data.remote.RetrofitInstance
import com.example.weatherapp.repository.WeatherRepository

object WeatherRepositoryInstance {

    // Hàm khởi tạo repository với context
    fun provideRepository(context: Context): WeatherRepository {
        val database = WeatherDatabase.invoke(context)
        val dao = database.weatherDao()
        val apiService = RetrofitInstance.api  // instance retrofit đã tạo
        return WeatherRepository(apiService, dao)
    }
}
