package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Set up BottomNavigationView
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigation.selectedItemId = R.id.nav_chat
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    val intent = Intent(this, DashboardActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_home -> {
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_settings -> {
                    val intent = Intent(this, SettingsActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_chat -> {
                    // Already in ProfileActivity
                    true
                }
                else -> false
            }
        }

        // Helper function to set up toggle items
        fun setupToggleItem(itemId: Int, iconResId: Int, title: String, initialChecked: Boolean = true, clickAction: () -> Unit) {
            val view = findViewById<LinearLayout>(itemId)
            view.findViewById<ImageView>(R.id.item_icon).setImageResource(iconResId)
            view.findViewById<TextView>(R.id.item_title).text = title
            view.findViewById<Switch>(R.id.item_toggle).isChecked = initialChecked

            view.setOnClickListener {
                view.findViewById<Switch>(R.id.item_toggle).toggle()
                clickAction()
            }
        }

        // Example usage of setupToggleItem (add your actual items as needed)
        // setupToggleItem(R.id.item_notifications, R.drawable.ic_notifications, "Notifications") {
        //     Toast.makeText(this, "Notifications toggled", Toast.LENGTH_SHORT).show()
        // }
    }
}
