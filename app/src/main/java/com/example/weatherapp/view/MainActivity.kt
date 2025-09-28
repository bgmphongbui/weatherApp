package com.example.weatherapp.view

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.weatherapp.R

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
//        val viewPager = findViewById<ViewPager2>(R.id.fragment_content)
//        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
//        val fragments = listOf(WeatherFragment(), NoteFragment(), SettingsFragment())
//        viewPager.adapter = object : FragmentStateAdapter(this) {
//            override fun getItemCount(): Int = fragments.size
//            override fun createFragment(position: Int): Fragment {
//                return fragments[position]
//            }
//        }
//        viewPager.isUserInputEnabled = false
//        bottomNav.setOnItemSelectedListener { item ->
//            when (item.itemId) {
//                R.id.homeButton -> viewPager.currentItem = 0
//                R.id.noteButton -> viewPager.currentItem = 1
//                R.id.settingsButton -> viewPager.currentItem = 2
//            }
//            true
//        }
    }
}