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



class climateanswers3 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                climateanswersscreen3()
            }
        }
    }
}

@Composable
fun climateanswersscreen3(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context).inflate(R.layout.activity_climateanswers3, null, false)
            val climateexitbtn = view.findViewById<Button>(R.id.exitbuttoncq)
            val climatenextbtn = view.findViewById<Button>(R.id.nextbuttoncq)
            climateexitbtn?.setOnClickListener {
                val intent = Intent(context, ClimateQuizActivity::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }
            climatenextbtn?.setOnClickListener {
                val intent = Intent(context, climatequestions4::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            }

            view
        },
    )
}

@Preview(showBackground = true)
@Composable
fun climateanswer3Preview() {
    MaterialTheme {
        climateanswersscreen3()
    }
}