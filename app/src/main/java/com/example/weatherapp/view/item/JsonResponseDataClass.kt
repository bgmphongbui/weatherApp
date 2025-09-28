package com.example.weatherapp.view.item

data class Location(
    val name: String,
    val region: String,
    val country: String,
    val lat: Double,
    val lon: Double,
    val localtime: String
)

/*
data class get thuoc tinh 7 ngay
 */
data class Forecast(
    val forecastday: List<ForecastDay>
)

/*
data class get 2 thuoc tinh trong json: day and list<Hour>
 */
data class ForecastDay(
    val date_epoch: Long,
    val day: Day,
    val hour: List<Hour>
)

/*
data class lay thuoc tinh Day trong json: date, min, max, avg, condition
 */
data class Day(
    val maxtemp_c: Double,
    val mintemp_c: Double,
    val avgtemp_c: Double,
    val condition: Condition
)

/*
data class lay thuoc tinh gio trong json
 */
data class Hour(
    val time: String,
    val temp_c: Double,
    val condition: Condition,
    val is_day: Int
)

//data class thoi gian hien tai
data class Current(
    val temp_c: Double,
    val last_updated_epoch: Long,
    val last_updated: String,
    val condition: Condition,
    val is_day: Int
)

// icon thoi tiet
data class Condition(
    val text: String,
    val icon: String,
    val code: Int
)