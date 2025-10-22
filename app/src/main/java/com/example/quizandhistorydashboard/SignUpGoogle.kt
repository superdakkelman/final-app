package com.example.quizandhistorydashboard

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView

class SignUpGoogle : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GoogleScreen()
            }
        }
    }
}

@Composable
fun GoogleScreen(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context).inflate(R.layout.activity_signupgoogle, null, false)
            val btncontinuegoogle = view.findViewById<Button>(R.id.batongoog)
            val btncancel = view.findViewById<Button>(R.id.btnCancel)

            btncontinuegoogle.setOnClickListener {
                val customToastView = LayoutInflater.from(context).inflate(R.layout.custom_toast, null)
                val toastText = customToastView.findViewById<TextView>(R.id.toast_text)
                toastText.text = "Successfully logged in"

                with(Toast(context)) {
                    duration = Toast.LENGTH_SHORT
                    setGravity(Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL, 0, 200)
                    this.view = customToastView
                    show()
                }

                val intent = Intent(context, Badges::class.java)
                context.startActivity(intent)
            }
            btncancel.setOnClickListener {
                val intent = Intent(context, MainActivity::class.java)
                context.startActivity(intent)
            }
            view
        },
    )
}

@Preview(showBackground = true)
@Composable
fun SignUpGooglePreview() {
    MaterialTheme {
        GoogleScreen()
    }
}
