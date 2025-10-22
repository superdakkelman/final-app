package com.example.quizandhistorydashboard

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SnakeGame : AppCompatActivity() {

    private lateinit var snakeView: SnakeGameView
    private lateinit var scoreTextView: TextView
    private lateinit var levelTextView: TextView
    private lateinit var backButton: Button
    private lateinit var secretButton: Button
    private var level = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_snakegame)

        snakeView = findViewById(R.id.snake_view)
        scoreTextView = findViewById(R.id.score)
        levelTextView = findViewById(R.id.level)
        backButton = findViewById(R.id.back_button)
        secretButton = findViewById(R.id.secret_button)

        levelTextView.text = "Level: $level"

        snakeView.setOnScoreUpdatedListener { score ->
            runOnUiThread {
                scoreTextView.text = "Score: $score"
            }
        }

        snakeView.setOnGameWonListener { runOnUiThread { advanceLevel() } }

        snakeView.setOnGameOverListener {
            runOnUiThread {
                // Handle game over, e.g., show a dialog
            }
        }

        backButton.setOnClickListener {
            val intent = Intent(this, QuizandGames::class.java)
            startActivity(intent)
            finish()
        }

        secretButton.setOnClickListener { advanceLevel() }
    }

    private fun advanceLevel() {
        if (level < 5) {
            level++
            levelTextView.text = "Level: $level"
            snakeView.startNewGame()
        } else {
            showCongratulationsDialog()
        }
    }

    private fun showCongratulationsDialog() {
        QuizandGames.perfectScores++
        val dialog = AlertDialog.Builder(this)
            .setTitle("Congratulations!")
            .setMessage("You have completed all 5 levels!")
            .setPositiveButton("Play Again") { _, _ ->
                level = 1
                levelTextView.text = "Level: $level"
                snakeView.startNewGame()
            }
            .setNegativeButton("Back to Menu") { _, _ ->
                val intent = Intent(this, QuizandGames::class.java)
                startActivity(intent)
                finish()
            }
            .setCancelable(false)
            .show()

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.BLACK)
        dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
    }
}
