package com.example.quizandhistorydashboard

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class AboutUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aboutus)

        val backButton = findViewById<ImageView>(R.id.backButton)
        backButton.setOnClickListener {
            val fromActivity = intent.getStringExtra("FROM_ACTIVITY")
            if (fromActivity != null) {
                try {
                    val intent = Intent(this, Class.forName(fromActivity))
                    startActivity(intent)
                    finish() // Destroy this activity
                } catch (e: ClassNotFoundException) {
                    finish() // Fallback
                }
            } else {
                finish() // Default action
            }
        }
    }
}