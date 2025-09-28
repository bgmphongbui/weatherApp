package com.example.weatherapp.view.fragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.weatherapp.R
import com.example.weatherapp.service.WeatherUpdateService
import com.example.weatherapp.service.WeatherUpdateWorker
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.concurrent.TimeUnit

class MainFragment : Fragment(R.layout.fragment_main) {

    lateinit var viewPager: ViewPager2
    private lateinit var bottomNavigationView: BottomNavigationView
    private lateinit var weatherFragment: WeatherFragment
    private lateinit var noteFragment: NoteFragment
    private lateinit var dailyJournalFragment: DailyJournalFragment
    private lateinit var settingsFragment: SettingsFragment


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        weatherFragment = WeatherFragment()
        noteFragment = NoteFragment()
        dailyJournalFragment = DailyJournalFragment()
        settingsFragment = SettingsFragment()
        viewPager = view.findViewById(R.id.fragment_content)

        val workRequest = PeriodicWorkRequestBuilder<WeatherUpdateWorker>(1, TimeUnit.HOURS)
            .setInputData(workDataOf("location" to "Hanoi"))
            .build()

        WorkManager.getInstance(requireContext()).enqueueUniquePeriodicWork(
            "WeatherUpdateWork",
            ExistingPeriodicWorkPolicy.KEEP, // hoặc REPLACE
            workRequest
        )

        // Start Service
        val intent = Intent(requireContext(), WeatherUpdateService::class.java)
        intent.putExtra("location", "Hanoi")
        ContextCompat.startForegroundService(requireContext(), intent)


        val fragment = listOf(
            weatherFragment,
            noteFragment,
            dailyJournalFragment,
            settingsFragment
        )
        bottomNavigationView = view.findViewById(R.id.bottomNavigationView)

//        val adapter = MainPagerAdapter(this)
        viewPager.adapter = object : FragmentStateAdapter(this) {
            override fun createFragment(position: Int): Fragment {
                return when (position) {
                    0 -> weatherFragment
                    1 -> noteFragment
                    2 -> dailyJournalFragment
                    3 -> settingsFragment
                    else -> noteFragment
                }
            }

            override fun getItemCount(): Int = fragment.size
        }
        viewPager.offscreenPageLimit = 3
        viewPager.isUserInputEnabled = false


        // Đồng bộ BottomNavigation với ViewPager
        bottomNavigationView.setOnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.homeButton -> viewPager.setCurrentItem(0, false)
                R.id.noteButton -> viewPager.setCurrentItem(1, false)
                R.id.settingsButton -> viewPager.setCurrentItem(3, false)
            }
            true
        }

        // Khi vuốt ViewPager thì cập nhật BottomNavigation
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                Log.d("ViewPager", "Đã chuyển sang tab: $position")
                val menuItemId = when (position) {
                    0 -> R.id.homeButton
                    1 -> R.id.noteButton
                    3 -> R.id.settingsButton
                    else -> return
                }
                bottomNavigationView.selectedItemId = menuItemId
            }
        })
    }

    fun goToDailyJournalPage() {
        viewPager.currentItem = 2 // vị trí của DailyJournalFragment
    }
}
