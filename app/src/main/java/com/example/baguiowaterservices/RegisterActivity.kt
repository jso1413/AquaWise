package com.example.baguiowaterservices

import android.content.Intent // REQUIRED for navigation to LoginActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton // REQUIRED for the back button
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Binding to TextInputEditText is correct
        val username = findViewById<TextInputEditText>(R.id.username)
        val password = findViewById<TextInputEditText>(R.id.password)

        val registerButton = findViewById<Button>(R.id.registerButton)

        // ADDED: Binding for the new navigation buttons
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnSignIn = findViewById<Button>(R.id.btnSignIn) // MaterialButton inherits from Button

        // Handle registration logic
        registerButton.setOnClickListener {
            val user = username.text.toString()
            val pass = password.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty()) {
                Toast.makeText(this, "Registered: $user", Toast.LENGTH_SHORT).show()
                // Optional: Redirect to login or home after successful registration
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }

        // ADDED: Back button logic (takes user back to the previous screen)
        btnBack.setOnClickListener {
            finish()
        }

        // ADDED: Sign In button logic (takes user to the Login screen)
        btnSignIn.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            // Clear the activity stack so LoginActivity is the new root
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }
}