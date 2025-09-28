package com.example.weatherapp.view.item

import androidx.annotation.DrawableRes

data class ItemDaily(
    val temperature: String,
    @DrawableRes val weatherIconRes: Int,
    val daysOfWeek: String
)