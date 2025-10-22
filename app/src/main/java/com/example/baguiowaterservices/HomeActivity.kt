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


        // Bottom Navigation (Fixed and Updated for 4 items)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_home -> {
                    // Links All Services (Placeholder for Services List)
                    startActivity(Intent(this, MaintenanceActivity::class.java))
                    true
                }
                R.id.nav_settings -> {
                    // Links Settings to SettingsActivity
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                R.id.nav_chat -> {
                    // Links Chat to ProfileActivity (Placeholder for Chat)
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}