package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Set up the Toolbar (Back button)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Set up BottomNavigationView
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigation.selectedItemId = R.id.nav_settings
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
                    // Already in SettingsActivity
                    true
                }
                R.id.nav_chat -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Helper function to set content and click listener for an included list item
        fun setupItem(itemId: Int, title: String, iconResId: Int, clickAction: () -> Unit) {
            val view = findViewById<View>(itemId)
            view.findViewById<TextView>(R.id.item_title).text = title
            view.findViewById<ImageView>(R.id.item_icon).setImageResource(iconResId)
            view.setOnClickListener { clickAction() }
        }

        // --- Settings Group: Using existing drawables ---
        setupItem(R.id.item_terms_conditions, "Terms and Conditions", R.drawable.ic_note) {
            Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        setupItem(R.id.item_password, "Password", R.drawable.ic_settings) {
            Toast.makeText(this, "Password settings clicked", Toast.LENGTH_SHORT).show()
        }
        setupItem(R.id.item_notifications, "Notifications", R.drawable.ic_horn) {
            Toast.makeText(this, "Notification settings clicked", Toast.LENGTH_SHORT).show()
        }

        // --- More Group: Using existing drawables ---
        setupItem(R.id.item_rate_review, "Rate & Review", R.drawable.ic_bar_graph) {
            Toast.makeText(this, "Rate & Review clicked", Toast.LENGTH_SHORT).show()
        }
        setupItem(R.id.item_help, "Help", R.drawable.ic_water) {
            Toast.makeText(this, "Help clicked", Toast.LENGTH_SHORT).show()
        }

        // --- Log Out Button ---
        findViewById<View>(R.id.btnLogOut).setOnClickListener {
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        // Handler for Premium Membership card
        findViewById<View>(R.id.premium_card).setOnClickListener {
            Toast.makeText(this, "Upgrade for Premium clicked", Toast.LENGTH_SHORT).show()
        }
    }
}
