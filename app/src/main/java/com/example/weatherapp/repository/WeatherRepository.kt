package com.example.weatherapp.repository

import android.util.Log
import com.example.weatherapp.constant.AppConstant.API_KEY
import com.example.weatherapp.data.database.WeatherDao
import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.model.weather.CurrentWeatherEntity
import com.example.weatherapp.model.weather.DailyEntity
import com.example.weatherapp.model.weather.HourlyEntity
import com.example.weatherapp.utils.toCurrentEntity
import com.example.weatherapp.utils.toDayEntity
import com.example.weatherapp.utils.toHourEntity
import com.example.weatherapp.utils.toListDayEntities

import kotlin.collections.emptyList


class WeatherRepository(
    private val apiService: WeatherApiService,
    private val weatherDao: WeatherDao
) {

    suspend fun fetchWeather(location: String): Result<Unit> {
        return try {
            val response = apiService.getWeather(
                apiKey = API_KEY,
                location = location,
                days = 7
            )
            Log.w("WeatherAPI", "Fetched responese: $response")

            // 1. Mapping dữ liệu từ response
            val current: CurrentWeatherEntity = response.current.toCurrentEntity()
            val forecastList = response.forecast.forecastday
            val hourly: List<HourlyEntity>
            val daily: List<DailyEntity>
            if (forecastList.isNullOrEmpty()) {
                Log.w("Weather API Response", "No data return")
                hourly = emptyList()
                daily = emptyList()
            } else {
                hourly = forecastList
                    .firstOrNull()    // Chỉ lấy 24h hôm nay
                    ?.hour?.map { it.toHourEntity() }
                    ?: emptyList()
                daily = response.forecast.forecastday.map { it.toDayEntity() }
//                daily = forecastList

//                    .firstOrNull()    // Chỉ lấy 24h hôm nay
//                    ?.day?.map { it }
//                    ?: emptyList()

                Log.w("Weather API Response", "$hourly and ${daily}")
            }


            // 2. Ghi log (debug)
            Log.d("WeatherAPI", "Fetched Current: $current")
            Log.d("WeatherAPI", "Fetched Hourly Size: ${hourly.size}")
            Log.d("WeatherAPI", "Fetched Daily Size: ${daily.size}")

            // 3. Lưu vào Room DB
            weatherDao.clearCurrent()
            weatherDao.insertCurrent(current)

            weatherDao.clearHourly()
            weatherDao.insertHourly(hourly)

            weatherDao.clearDaily()
            weatherDao.insertDaily(daily)
            Log.d("WeatherAPI", "Fetched weather dao: ${weatherDao}")

            Result.success(Unit)

        } catch (e: Exception) {
            Log.e("API_Error", "API call failed: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

}
