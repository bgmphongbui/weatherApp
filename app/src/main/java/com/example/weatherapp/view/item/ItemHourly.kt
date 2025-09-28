package com.example.weatherapp.view.item

import androidx.annotation.DrawableRes

data class ItemHourly(
    val temperature: String,
    @DrawableRes val weatherIconRes: Int,
    val time: String
)