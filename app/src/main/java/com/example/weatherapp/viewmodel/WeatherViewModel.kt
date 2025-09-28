package com.example.weatherapp.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.database.WeatherDao
import com.example.weatherapp.model.weather.CurrentWeatherEntity
import com.example.weatherapp.model.weather.DailyEntity
import com.example.weatherapp.model.weather.HourlyEntity
import com.example.weatherapp.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository,
    private val dao: WeatherDao
) : ViewModel() {

    val currentWeather = MutableLiveData<CurrentWeatherEntity?>()
    val hourlyWeather = MutableLiveData<List<HourlyEntity>?>()
    val dailyWeather = MutableLiveData<List<DailyEntity>?>()

    fun loadWeather(location: String) {
        viewModelScope.launch {
            repository.fetchWeather(location)

            // doc gia tri tu DB
            val current = dao.getCurrent()
            val hourly = dao.getHourly()
            val daily = dao.getDaily()
            // Sau khi fetch xong, đọc lại từ DB
            currentWeather.postValue(current)
            hourlyWeather.postValue(hourly)
            dailyWeather.postValue(daily)
            Log.d("Data DB:","$current and ${hourly.size} and ${daily.size}")
        }
    }
}
