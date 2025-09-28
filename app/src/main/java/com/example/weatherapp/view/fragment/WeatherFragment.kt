package com.example.weatherapp.view.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.weatherapp.R
import com.example.weatherapp.constant.AppConstant.LOCATION
import com.example.weatherapp.data.database.WeatherDatabase
import com.example.weatherapp.di.WeatherRepositoryInstance
import com.example.weatherapp.view.adapter.DailyForecastAdapter
import com.example.weatherapp.view.adapter.HourlyForecastAdapter
import com.example.weatherapp.view.item.ItemDaily
import com.example.weatherapp.view.item.ItemHourly
import com.example.weatherapp.viewmodel.WeatherViewModel
import com.example.weatherapp.viewmodel.WeatherViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


//fun getIconRes(iconUrl: String?): Int {
//    return when {
//        iconUrl?.contains("sun") ?: false  -> R.drawable.sun
//        iconUrl?.contains("moon") ?: false -> R.drawable.moon
//        iconUrl?.contains("rain") ?: false -> R.drawable.rainy_day
//        iconUrl?.contains("cloud") ?: false -> R.drawable.cloudy
//        iconUrl?.contains("storm") ?: false -> R.drawable.storm
//        else -> R.drawable.sun
//    }
//}
fun getIconRes(iconUrl: String?): Int {
    if (iconUrl.isNullOrEmpty()) return R.drawable.baseline_error_24

    return when {
        iconUrl.contains("113") -> R.drawable.sun                  // Clear / Sunny
        iconUrl.contains("116") -> R.drawable.party_cloudy        // Partly cloudy
        iconUrl.contains("119") || iconUrl.contains("122") -> R.drawable.cloudy // Cloudy / Overcast
        iconUrl.contains("143") || iconUrl.contains("248") || iconUrl.contains("260") -> R.drawable.fog // Mist / Fog
        iconUrl.contains("176") || iconUrl.contains("263") || iconUrl.contains("266") ||
                iconUrl.contains("293") || iconUrl.contains("296") || iconUrl.contains("299") ||
                iconUrl.contains("302") || iconUrl.contains("308") -> R.drawable.rainy_day // Light to heavy rain
        iconUrl.contains("281") || iconUrl.contains("284") ||
                iconUrl.contains("317") || iconUrl.contains("320") -> R.drawable.sleet // Sleet / Freezing drizzle
        iconUrl.contains("179") || iconUrl.contains("326") || iconUrl.contains("332") ||
                iconUrl.contains("338") || iconUrl.contains("368") || iconUrl.contains("371") ||
                iconUrl.contains("395") -> R.drawable.snow // Snow
        iconUrl.contains("200") || iconUrl.contains("386") || iconUrl.contains("389") || iconUrl.contains("356")-> R.drawable.storm // Thunderstorm
        iconUrl.contains("moon") -> R.drawable.moon // Optional: use moon for night clear
        else -> R.drawable.baseline_error_24 // Fallback icon
    }
}


fun formatTime(epoch: Long): String {
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(Date(epoch * 1000))
}

fun formatDate(epoch: Long): String {
    val sdf = SimpleDateFormat("EEE", Locale.getDefault()) // Mon, Tue, etc.
    return sdf.format(Date(epoch * 1000))
}


/**
 * A simple [Fragment] subclass.
 * Use the [WeatherFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class WeatherFragment : Fragment(R.layout.fragment_weather) {
    /*
        override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_weather, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val listWeatherOfWeek = view.findViewById<LinearLayout>(R.id.layoutCardContainer)
        val list = listOf(
            ItemDaily("19°C", R.drawable.sun, "Mon"),
            ItemDaily("18°C", R.drawable.moon, "Tue"),
            ItemDaily("18°C", R.drawable.storm, "Wed"),
            ItemDaily("18°C", R.drawable.cloudy, "Thu"),
            ItemDaily("18°C", R.drawable.rainy_day, "Fri"),
            ItemDaily("18°C", R.drawable.rainy_day, "Sat"),
            ItemDaily("18°C", R.drawable.rainy_day, "Sun")
        )
        val inflater = LayoutInflater.from(requireContext())
        for (day in list) {
            val itemView = inflater.inflate(R.layout.card_weather_day, listWeatherOfWeek, false)
            itemView.findViewById<TextView>(R.id.temperature_daily).text =
                day.temperature
            itemView.findViewById<ImageView>(R.id.weather_daily)
                .setImageResource(day.weatherIconRes)
            itemView .findViewById<TextView>(R.id.days_of_week).text = day.daysOfWeek

            listWeatherOfWeek.addView(itemView)
        }


        val recyclerView = view.findViewById<RecyclerView>(R.id.layout_hourly_forecast)
        recyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        val forecastList = listOf(
            ItemHourly("19°C", R.drawable.sun, "15.00"),
            ItemHourly("18°C", R.drawable.moon, "16.00"),
            ItemHourly("18°C", R.drawable.storm, "17.00"),
            ItemHourly("18°C", R.drawable.cloudy, "18.00"),
            ItemHourly("18°C", R.drawable.rainy_day, "19.00"),
            ItemHourly("18°C", R.drawable.rainy_day, "20.00"),
            ItemHourly("18°C", R.drawable.rainy_day, "21.00"),
            ItemHourly("18°C", R.drawable.rainy_day, "22.00"),
            ItemHourly("18°C", R.drawable.rainy_day, "23.00"),
            ItemHourly("18°C", R.drawable.rainy_day, "24.00")
        )
        val adapter = HourlyForecastAdapter(forecastList)
        recyclerView.adapter = adapter
    }

     */
    private lateinit var viewModel: WeatherViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_weather, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = WeatherDatabase.invoke(requireContext()).weatherDao()
        val repository = WeatherRepositoryInstance.provideRepository(requireContext())
        val factory = WeatherViewModelFactory(repository, dao)


        viewModel = ViewModelProvider(
            this,
            WeatherViewModelFactory(repository, dao)
        )[WeatherViewModel::class.java]
        observeWeatherData(view)
        viewModel.loadWeather(LOCATION) // Gọi API + load từ DB


        val weatherViewModel = ViewModelProvider(this, factory).get(WeatherViewModel::class.java)

        // Đặt observer
        weatherViewModel.currentWeather.observe(viewLifecycleOwner) { current ->
            Log.d("Observed Current", "$current")
            // Cập nhật UI
        }

        weatherViewModel.hourlyWeather.observe(viewLifecycleOwner) { hourly ->
            Log.d("Observed Current", "$hourly")
            // Cập nhật UI
        }

        weatherViewModel.dailyWeather.observe(viewLifecycleOwner) { daily ->
            Log.d("Observed Current", "$daily")
            // Cập nhật UI
        }

    }

    @SuppressLint("SetTextI18n")
    private fun observeWeatherData(view: View) {
        viewModel.currentWeather.observe(viewLifecycleOwner) { current ->
            if (current != null) {
                view.findViewById<TextView>(R.id.text_temperature).text = "${current.temp}°C"
                view.findViewById<ImageView>(R.id.image_weather_main).load("https:${current.icon}")
            } else {
                Log.w("Weather Fragment", "Current value is null")
            }
        }

        viewModel.hourlyWeather.observe(viewLifecycleOwner) { hourlyList ->
            val recyclerView = view.findViewById<RecyclerView>(R.id.layout_hourly_forecast)

            recyclerView.layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val forecastList = hourlyList?.map {
                ItemHourly("${it.temp}°C", getIconRes(it.icon), formatTime(it.dateTimeEpoch))
            }
            recyclerView.adapter = HourlyForecastAdapter(forecastList)
        }

        viewModel.dailyWeather.observe(viewLifecycleOwner) { dailyList ->
            val recyclerView = view.findViewById<RecyclerView>(R.id.layout_daily_forecast)
            if (dailyList != null) {
                val today = dailyList[0]
                val dayOfWeek = formatDayOfWeek(today.dateEpoch)
                val minTemp = today.minTemp
                val maxTemp = today.maxTemp
                val textLocation = view.findViewById<TextView>(R.id.text_location)
                textLocation.text = "$dayOfWeek, $LOCATION\nMax: $maxTemp'C     Min: $minTemp'C"
            }
            recyclerView.layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            val forecastList = dailyList?.map {
                ItemDaily("${it.avgtemp_c}°C", getIconRes(it.icon), formatDayOfWeek(it.dateEpoch))
            }
            recyclerView.adapter = DailyForecastAdapter(forecastList)
        }

//        viewModel.dailyWeather.observe(viewLifecycleOwner) { dailyList ->
//            val container = view.findViewById<LinearLayout>(R.id.layout_daily_forecast)
//            container.removeAllViews()
//            val inflater = LayoutInflater.from(requireContext())
//            if (dailyList != null) {
//                val today = dailyList[0]
//                val dayOfWeek = formatDayOfWeek(today.dateEpoch)
//                val minTemp = today.minTemp
//                val maxTemp = today.maxTemp
//                val textLocation = view.findViewById<TextView>(R.id.text_location)
//                textLocation.text="$dayOfWeek, $LOCATION\nMax: $maxTemp'C     Min: $minTemp'C"
//
//                for (item in dailyList) {
//                    val itemView = inflater.inflate(R.layout.card_weather_day, container, false)
//                    itemView.findViewById<TextView>(R.id.temperature_daily).text =
//                        "${item.avgtemp_c}°C"
//                    itemView.findViewById<ImageView>(R.id.weather_daily)
//                        .setImageResource(getIconRes(item.icon))
//                    itemView.findViewById<TextView>(R.id.days_of_week).text =
//                        formatDate(item.dateEpoch)
//                    container.addView(itemView)
//                }
//            }
//        }
    }

    fun formatDayOfWeek(epochSeconds: Long): String {
        val sdf = SimpleDateFormat("EEE", Locale.getDefault())
        val date = Date(epochSeconds * 1000)  // epoch (giây) -> millis
        return sdf.format(date)
    }

}