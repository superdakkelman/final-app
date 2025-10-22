package com.example.quizandhistorydashboard

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.gridlayout.widget.GridLayout

class MemoryGame : AppCompatActivity() {

    private val imagesMap = mapOf(
        "backcard" to R.drawable.backcard,
        "garbage" to R.drawable.garbage,
        "leaves" to R.drawable.leaves,
        "recycle" to R.drawable.recycle,
        "trashbin" to R.drawable.trashbin
    )

    private val cardTypes = listOf(
        "garbage", "leaves", "recycle", "trashbin",
        "garbage_tint1", "leaves_tint1", "recycle_tint1", "trashbin_tint1",
        "garbage_tint2", "leaves_tint2", "recycle_tint2", "trashbin_tint2"
    )
    private var cardPairs = mutableListOf<String>()

    private lateinit var cardViews: MutableList<ImageView>
    private lateinit var scoreText: TextView
    private lateinit var levelText: TextView
    private lateinit var btnBack: Button
    private lateinit var secretNextLevelButton: Button
    private var score = 0
    private var totalPairs = 0

    private var firstCard: ImageView? = null
    private var secondCard: ImageView? = null
    private var firstType: String? = null
    private var secondType: String? = null
    private var isProcessing = false

    private var currentLevel = 1
    private val maxLevel = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_memorygame)

        scoreText = findViewById(R.id.scoreText)
        levelText = findViewById(R.id.levelText)
        btnBack = findViewById(R.id.btnBack)
        secretNextLevelButton = findViewById(R.id.secretNextLevelButton)

        btnBack.setOnClickListener {
            val intent = Intent(this, QuizandGames::class.java)
            startActivity(intent)
            finish()
        }

        secretNextLevelButton.setOnClickListener {
            if (currentLevel < maxLevel) {
                currentLevel++
                startNewLevel()
            } else {
                showGameFinishedDialog()
            }
        }

        startNewLevel()
    }

    private fun startNewLevel() {
        score = 0
        updateScore()
        levelText.text = "Level: $currentLevel"

        val numPairs = 2 * (currentLevel + 1)
        totalPairs = numPairs
        val typesForLevel = cardTypes.shuffled().take(numPairs)
        cardPairs = (typesForLevel + typesForLevel).shuffled().toMutableList()

        setupCardGrid()
    }

    private fun setupCardGrid() {
        val cardGrid = findViewById<GridLayout>(R.id.cardGrid)
        cardGrid.removeAllViews()
        cardViews = mutableListOf()

        val numCards = cardPairs.size
        cardGrid.columnCount = if (numCards > 12) 4 else 3

        for (i in 0 until numCards) {
            val iv = ImageView(this)
            val type = cardPairs[i]
            iv.tag = type
            iv.setImageResource(imagesMap["backcard"]!!)
            iv.setOnClickListener { onCardClicked(iv) }

            val params = GridLayout.LayoutParams()
            params.width = 80.dpToPx()
            params.height = 100.dpToPx()
            params.setMargins(4.dpToPx(), 4.dpToPx(), 4.dpToPx(), 4.dpToPx())
            iv.layoutParams = params

            cardGrid.addView(iv)
            cardViews.add(iv)
        }
    }

    private fun onCardClicked(card: ImageView) {
        if (isProcessing || card == firstCard || card.tag == "matched") return

        val type = card.tag as String
        flipCard(card, type)

        if (firstCard == null) {
            firstCard = card
            firstType = type
        } else if (secondCard == null) {
            secondCard = card
            secondType = type

            if (firstType == secondType) {
                score++
                updateScore()
                firstCard?.tag = "matched"
                secondCard?.tag = "matched"
                highlightMatch(firstCard, secondCard)
                resetSelection()
                checkGameEnd()
            } else {
                isProcessing = true
                Handler(Looper.getMainLooper()).postDelayed({
                    flipCard(firstCard!!, "backcard")
                    flipCard(secondCard!!, "backcard")
                    resetSelection()
                    isProcessing = false
                }, 1000)
            }
        }
    }

    private fun flipCard(card: ImageView, type: String) {
        card.animate()
            .rotationY(90f)
            .setDuration(150)
            .withEndAction {
                if (type == "backcard") {
                    card.setImageResource(R.drawable.backcard)
                    card.clearColorFilter()
                } else {
                    val baseType = type.split("_").first()
                    card.setImageResource(imagesMap[baseType]!!)

                    if (type.contains("_tint1")) {
                        card.setColorFilter(Color.argb(150, 100, 100, 255)) // Light Blue tint
                    } else if (type.contains("_tint2")) {
                        card.setColorFilter(Color.argb(150, 255, 100, 100)) // Light Red tint
                    } else {
                        card.clearColorFilter()
                    }
                }
                card.animate().rotationY(0f).duration = 150
            }.start()
    }

    private fun highlightMatch(card1: ImageView?, card2: ImageView?) {
        card1?.setBackgroundColor(Color.GREEN)
        card2?.setBackgroundColor(Color.GREEN)
    }

    private fun updateScore() {
        scoreText.text = "Score: $score"
    }

    private fun resetSelection() {
        firstCard = null
        secondCard = null
        firstType = null
        secondType = null
    }

    private fun checkGameEnd() {
        if (score == totalPairs) {
            if (currentLevel < maxLevel) {
                currentLevel++
                Handler(Looper.getMainLooper()).postDelayed({ startNewLevel() }, 1000)
            } else {
                showGameFinishedDialog()
            }
        }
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

    private fun Int.dpToPx(): Int {
        val density = resources.displayMetrics.density
        return (this * density).toInt()
    }
}
