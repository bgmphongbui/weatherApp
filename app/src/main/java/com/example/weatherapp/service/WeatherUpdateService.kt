package com.example.weatherapp.service

import android.annotation.SuppressLint
import com.example.weatherapp.R
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.weatherapp.constant.AppConstant.LOCATION
import com.example.weatherapp.di.WeatherRepositoryInstance
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class WeatherUpdateService : Service() {

    private val coroutineScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForegroundService()
        val location = intent?.getStringExtra("location") ?: LOCATION

        // Gọi API và lưu DB
        coroutineScope.launch {
            try {
                val repository = WeatherRepositoryInstance.provideRepository(applicationContext)
                repository.fetchWeather(location)
                Log.d("Data DB WeatherUpdateService:", "${repository}")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        // Nếu bị kill, không restart
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onDestroy() {
        Log.d("Data DB WeatherUpdateService:", "onDestroy")
        coroutineScope.cancel()
    }

    @SuppressLint("ForegroundServiceType")
    private fun startForegroundService() {
        Log.w("PhongLH15 startForegroundService", "Service is start")
        val channelId = "weather_update_channel"
        val notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val channel = NotificationChannel(
            channelId,
            "Weather Update Service",
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Weather updating...")
            .setContentText("Updating weather in background")
            .setSmallIcon(R.drawable.party_cloudy)
            .build()

        startForeground(1, notification)
    }
}
