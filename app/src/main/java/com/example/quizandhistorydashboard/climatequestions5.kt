package com.example.quizandhistorydashboard

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme



class climatequestions5 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                climatequestionsscreen5()
            }
        }
    }
}

@Composable
fun climatequestionsscreen5(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context).inflate(R.layout.activity_climatequestions5, null, false)
            val climateexitbtn = view.findViewById<Button>(R.id.exitbuttoncq)
            val cqanswer1btn = view.findViewById<Button>(R.id.cqanswer1)
            val cqanswer2btn = view.findViewById<Button>(R.id.cqanswer2)
            val cqanswer3btn = view.findViewById<Button>(R.id.cqanswer3)
            val cqanswer4btn = view.findViewById<Button>(R.id.cqanswer4)

            climateexitbtn?.setOnClickListener {
                val intent = Intent(context, ClimateQuizActivity::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }
            cqanswer1btn?.setOnClickListener {
                val intent = Intent(context, climateanswers5::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }
            cqanswer2btn?.setOnClickListener {
                val intent = Intent(context, climateanswers5::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }
            cqanswer3btn?.setOnClickListener {
                val intent = Intent(context, climateanswers5::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }
            cqanswer4btn?.setOnClickListener {
                val intent = Intent(context, climateanswers5::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }
            view
        },
    )
}

@Preview(showBackground = true)
@Composable
fun climatequestions5Preview() {
    MaterialTheme {
        climatequestionsscreen5()
    }
}