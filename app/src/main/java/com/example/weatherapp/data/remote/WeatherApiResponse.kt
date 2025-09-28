package com.example.weatherapp.data.remote

import com.example.weatherapp.view.item.Current
import com.example.weatherapp.view.item.Forecast
import com.example.weatherapp.view.item.Location

/*
Data class ánh xạ JSON trả về từ API.
 */
data class WeatherApiResponse(
    val location: Location,
    val current: Current,
    val forecast: Forecast
)
