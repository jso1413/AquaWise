package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Set up the Toolbar (Back button)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        // THIS ENABLES THE BACK BUTTON FUNCTIONALITY
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Helper function to set content and click listener for an included list item
        fun setupItem(itemId: Int, title: String, iconResId: Int, clickAction: () -> Unit) {
            val view = findViewById<View>(itemId)
            view.findViewById<TextView>(R.id.item_title).text = title
            // Use ImageView.setImageResource for the left icon
            view.findViewById<ImageView>(R.id.item_icon).setImageResource(iconResId)

            view.setOnClickListener {
                clickAction()
            }
        }

        // --- Settings Group: Using existing drawables ---
        setupItem(R.id.item_profile, "Profile", R.drawable.ic_profile) {
            Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        // Using ic_settings (wrench) as a substitute for the lock icon
        setupItem(R.id.item_password, "Password", R.drawable.ic_settings) {
            Toast.makeText(this, "Password settings clicked", Toast.LENGTH_SHORT).show()
        }
        // Using ic_horn (report icon) as a substitute for the notification icon
        setupItem(R.id.item_notifications, "Notifications", R.drawable.ic_horn) {
            Toast.makeText(this, "Notification settings clicked", Toast.LENGTH_SHORT).show()
        }

        // --- More Group: Using existing drawables ---
        // Using ic_bar_graph as a substitute
        setupItem(R.id.item_rate_review, "Rate & Review", R.drawable.ic_bar_graph) {
            Toast.makeText(this, "Rate & Review clicked", Toast.LENGTH_SHORT).show()
        }
        // Using ic_water as a substitute
        setupItem(R.id.item_help, "Help", R.drawable.ic_water) {
            Toast.makeText(this, "Help clicked", Toast.LENGTH_SHORT).show()
        }

        // --- Log Out Button ---
        // Icon is set in XML to ic_wrench, text color is red
        findViewById<View>(R.id.btnLogOut).setOnClickListener {
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show()
            // Redirect to LoginActivity after logout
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
