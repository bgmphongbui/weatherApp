package com.example.weatherapp.utils

import com.example.weatherapp.model.weather.CurrentWeatherEntity
import com.example.weatherapp.model.weather.DailyEntity
import com.example.weatherapp.model.weather.HourlyEntity
import com.example.weatherapp.view.item.Current
import com.example.weatherapp.view.item.Day
import com.example.weatherapp.view.item.Forecast
import com.example.weatherapp.view.item.ForecastDay
import com.example.weatherapp.view.item.Hour
import java.text.SimpleDateFormat
import java.util.Locale

/*
Forecast -> list Forecast Day
 */
fun ForecastDay.toDayEntity(): DailyEntity {
    return DailyEntity(
        dateEpoch = this.day.dateEpoch,
        avgtemp_c = this.day.avgtemp_c,
        minTemp = this.day.mintemp_c,
        maxTemp = this.day.maxtemp_c,
        icon = this.day.icon ?: "//cdn.weatherapi.com/weather/64x64/day/113.png"
    )
}


fun Forecast.toListDayEntities(): List<DailyEntity> {
    return this.forecastday.map { it.toDayEntity() }
}

/*
mapping tu data class thoi gian hien tai sang DAO Current Entity
 */
fun ForecastDay.toListHourEntities(): List<HourlyEntity> {
    return hour.map { it.toHourEntity() }
}

fun Hour.toHourEntity(): HourlyEntity {
    return HourlyEntity(
        dateTimeEpoch = parseTimeToEpoch(this.time),
        temp = this.temp_c,
        icon = this.condition.icon
    )
}


/*
mapping tu data class thoi gian hien tai sang DAO Current Entity
 */
fun Current.toCurrentEntity(): CurrentWeatherEntity {
    return CurrentWeatherEntity(
        id = null,
        dateTime = this.last_updated,
        dateTimeEpoch = this.last_updated_epoch,
        temp = this.temp_c,
        icon = this.condition.icon,
        isDay = this.is_day
    )
}

/*
Convert time to Epoch
 */
fun parseTimeToEpoch(time: String): Long {
    return try {
        val format = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        val date = format.parse(time)
        date?.time?.div(1000) ?: 0L // epoch seconds
    } catch (e: Exception) {
        e.printStackTrace()
        0L
    }
}


