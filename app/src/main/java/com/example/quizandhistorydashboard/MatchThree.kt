package com.example.quizandhistorydashboard

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MatchThree : AppCompatActivity() {

    private lateinit var matchThreeView: MatchThreeView
    private lateinit var scoreTextView: TextView
    private lateinit var movesTextView: TextView
    private lateinit var backButton: Button
    private lateinit var levelTextView: TextView

    private var currentLevel = 1
    private val maxLevel = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_matchthree)

        matchThreeView = findViewById(R.id.match_three_view)
        scoreTextView = findViewById(R.id.score)
        movesTextView = findViewById(R.id.moves)
        backButton = findViewById(R.id.back_button)
        levelTextView = findViewById(R.id.level_text)

        matchThreeView.setOnScoreUpdatedListener { score ->
            runOnUiThread {
                scoreTextView.text = "Score: $score"
            }
        }

        matchThreeView.setOnMovesUpdatedListener { moves ->
            runOnUiThread {
                movesTextView.text = "Moves: $moves"
            }
        }

        matchThreeView.setOnScoreGoalReachedListener {
            runOnUiThread {
                if (currentLevel < maxLevel) {
                    currentLevel++
                    startNewLevel()
                } else {
                    showGameFinishedDialog()
                }
            }
        }

        backButton.setOnClickListener {
            val intent = Intent(this, QuizandGames::class.java)
            startActivity(intent)
            finish()
        }
        startNewLevel()
    }

    private fun startNewLevel() {
        levelTextView.text = "Level $currentLevel"
        matchThreeView.startNewGame()
        movesTextView.text = "Moves: 0"
    }

    private fun showGameFinishedDialog() {
        QuizandGames.perfectScores++
        val dialog = AlertDialog.Builder(this)
            .setTitle("Congratulations!")
            .setMessage("You have completed all the levels!")
            .setPositiveButton("Play Again") { _, _ ->
                currentLevel = 1
                startNewLevel()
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