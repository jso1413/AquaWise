package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Buttons (Navigation to core features)
        val btnWaterQuality = findViewById<Button>(R.id.btnWaterQuality)
        val btnWaterUsage = findViewById<Button>(R.id.btnWaterUsage)
        val btnMaintenance = findViewById<Button>(R.id.btnMaintenance)
        val btnReport = findViewById<Button>(R.id.btnReport)

        btnWaterUsage.setOnClickListener {
            Toast.makeText(this, "Go to Usage Tracker page", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, UsageTrackerActivity::class.java)
            startActivity(intent)
        }

        btnWaterQuality.setOnClickListener {
            Toast.makeText(this, "Go to Water Quality Page", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, WaterQualityActivity::class.java)
            startActivity(intent)
        }

        btnMaintenance.setOnClickListener {
            Toast.makeText(this, "Go to Maintenance page", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MaintenanceActivity::class.java)
            startActivity(intent)
        }

        btnReport.setOnClickListener {
            Toast.makeText(this, "Go to Report page", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ReportActivity::class.java)
            startActivity(intent)
        }


        // Bottom Navigation (Fixed Initial Highlight and Swapped Destinations)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        // FIX: Set the All Services button as the default selected item when HomeActivity loads.
        // This ensures the visual highlight matches the Home Activity screen (via All Services).
        bottomNavigation.selectedItemId = R.id.nav_home

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    // Action: Home button goes to Dashboard
                    Toast.makeText(this, "Dashboard", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, DashboardActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_home -> {
                    // Action: All Services button goes to Home Activity
                    Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()

                    // If we're already on Home, don't launch again, just return true.
                    if (this::class.java == HomeActivity::class.java) return@setOnItemSelectedListener true

                    val intent = Intent(this, HomeActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_settings -> {
                    // Action: Go to Settings
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                R.id.nav_chat -> {
                    // Action: Go to Profile
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}