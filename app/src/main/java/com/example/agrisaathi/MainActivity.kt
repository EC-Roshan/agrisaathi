package com.example.agrisaathi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // User Login button opens LoginActivity
        findViewById<Button>(R.id.userLoginBtn).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        // New Farmer button shows a toast (replace with registration logic later)
        findViewById<Button>(R.id.newFarmerBtn).setOnClickListener {
            Toast.makeText(this, "New Farmer clicked", Toast.LENGTH_SHORT).show()
        }

        // Optional: handle bottom bar buttons if needed
        findViewById<ImageButton>(R.id.resetBtn)?.setOnClickListener {
            Toast.makeText(this, "Reset clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.helpBtn)?.setOnClickListener {
            Toast.makeText(this, "Help clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.settingsBtn)?.setOnClickListener {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
        }
    }
}