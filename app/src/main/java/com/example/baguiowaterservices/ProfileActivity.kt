package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.widget.Switch  // <--- ADD THIS IMPORT
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
// import com.google.android.material.bottomnavigation.BottomNavigationView // Removed unnecessary import

class ProfileActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView // This is still likely unresolved if BottomNavigationView is not imported or used.

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // The rest of your setupProfileItem and setupToggleItem functions rely on this import.

        // ... (rest of the onCreate content)

        // Helper function to set up toggle items
        fun setupToggleItem(itemId: Int, iconResId: Int, title: String, initialChecked: Boolean = true, clickAction: () -> Unit) {
            val view = findViewById<LinearLayout>(itemId)
            view.findViewById<ImageView>(R.id.item_icon).setImageResource(iconResId)
            view.findViewById<TextView>(R.id.item_title).text = title
            view.findViewById<Switch>(R.id.item_toggle).isChecked = initialChecked

            // Set action for the whole row/toggle itself
            view.setOnClickListener {
                view.findViewById<Switch>(R.id.item_toggle).toggle()
                clickAction()
            }
        }

        // ... (Calls to setupBaseItem and setupToggleItem)
    }
}