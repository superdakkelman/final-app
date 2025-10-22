package com.example.quizandhistorydashboard

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.random.Random

class MatchThreeView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private val boardSize = 8
    private val board = Array(boardSize) { IntArray(boardSize) }
    private var pieceSize = 0
    private val pieceBitmaps = mutableListOf<Bitmap>()
    private var score = 0
    private var moves = 0
    private var selectedX = -1
    private var selectedY = -1
    private var isProcessing = false

    private val handler = Handler(Looper.getMainLooper())
    private var onScoreUpdated: ((Int) -> Unit)? = null
    private var onMovesUpdated: ((Int) -> Unit)? = null
    private var onScoreGoalReached: (() -> Unit)? = null

    init {
        loadBitmaps()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        pieceSize = w / boardSize
        startNewGame()
        invalidate()
    }

    private fun loadBitmaps() {
        val drawableIds = listOf(
            R.drawable.leaves,
            R.drawable.recycle,
            R.drawable.garbage,
            R.drawable.trashbin
        )
        drawableIds.forEach { id ->
            pieceBitmaps.add(BitmapFactory.decodeResource(resources, id))
        }
    }

    fun startNewGame() {
        score = 0
        moves = 0
        do {
            for (i in 0 until boardSize) {
                for (j in 0 until boardSize) {
                    board[i][j] = Random.nextInt(pieceBitmaps.size)
                }
            }
        } while (findAndMarkMatches(true))
        onScoreUpdated?.invoke(score)
        onMovesUpdated?.invoke(moves)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (pieceSize == 0) return

        for (i in 0 until boardSize) {
            for (j in 0 until boardSize) {
                if (board[i][j] != -1) {
                    val piece = board[i][j]
                    val destRect = Rect(j * pieceSize, i * pieceSize, (j + 1) * pieceSize, (i + 1) * pieceSize)
                    canvas.drawBitmap(pieceBitmaps[piece], null, destRect, null)
                }
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (isProcessing || event.action != MotionEvent.ACTION_DOWN) {
            return true
        }

        val x = (event.y / pieceSize).toInt()
        val y = (event.x / pieceSize).toInt()

        if (x < 0 || x >= boardSize || y < 0 || y >= boardSize) {
            return true
        }

        if (selectedX == -1) {
            selectedX = x
            selectedY = y
        } else {
            if (areAdjacent(selectedX, selectedY, x, y)) {
                swap(selectedX, selectedY, x, y)
                moves++
                onMovesUpdated?.invoke(moves)
                isProcessing = true
                handler.postDelayed({
                    if (!findAndMarkMatches(false)) {
                        swap(selectedX, selectedY, x, y) // Swap back if no match
                        moves-- // Decrement moves if no match
                        onMovesUpdated?.invoke(moves)
                        isProcessing = false
                        invalidate()
                    } else {
                        handleMatches()
                    }
                    selectedX = -1
                    selectedY = -1
                }, 300)
            } else {
                selectedX = x
                selectedY = y
            }
        }
        invalidate()
        return true
    }

    private fun areAdjacent(x1: Int, y1: Int, x2: Int, y2: Int): Boolean {
        return (kotlin.math.abs(x1 - x2) == 1 && y1 == y2) || (kotlin.math.abs(y1 - y2) == 1 && x1 == x2)
    }

    private fun swap(x1: Int, y1: Int, x2: Int, y2: Int) {
        val temp = board[x1][y1]
        board[x1][y1] = board[x2][y2]
        board[x2][y2] = temp
    }

    private fun findAndMarkMatches(initialCheck: Boolean): Boolean {
        val matchBoard = Array(boardSize) { BooleanArray(boardSize) { false } }
        var foundMatch = false

        for (i in 0 until boardSize) {
            for (j in 0 until boardSize) {
                val piece = board[i][j]
                if (piece == -1) continue

                if (j < boardSize - 2 && board[i][j + 1] == piece && board[i][j + 2] == piece) {
                    foundMatch = true
                    for (k in 0..2) matchBoard[i][j + k] = true
                }
                if (i < boardSize - 2 && board[i + 1][j] == piece && board[i + 2][j] == piece) {
                    foundMatch = true
                    for (k in 0..2) matchBoard[i + k][j] = true
                }
            }
        }

        if (foundMatch && !initialCheck) {
            var matches = 0
            for (i in 0 until boardSize) {
                for (j in 0 until boardSize) {
                    if (matchBoard[i][j]) {
                        matches++
                        board[i][j] = -1
                    }
                }
            }
            score += matches * 10
            onScoreUpdated?.invoke(score)
            if (score >= 1000) {
                onScoreGoalReached?.invoke()
            }
        }

        return foundMatch
    }

    private fun handleMatches() {
        dropPieces()
        fillEmptySpaces()

        handler.postDelayed({
            if (findAndMarkMatches(false)) {
                handleMatches()
            } else {
                isProcessing = false
            }
            invalidate()
        }, 300)
    }

    private fun dropPieces() {
        for (j in 0 until boardSize) {
            val emptyCells = mutableListOf<Int>()
            for (i in boardSize - 1 downTo 0) {
                if (board[i][j] == -1) {
                    emptyCells.add(i)
                } else if (emptyCells.isNotEmpty()) {
                    val targetRow = emptyCells.removeAt(0)
                    board[targetRow][j] = board[i][j]
                    board[i][j] = -1
                    emptyCells.add(i)
                }
            }
        }
    }

    private fun fillEmptySpaces() {
        for (i in 0 until boardSize) {
            for (j in 0 until boardSize) {
                if (board[i][j] == -1) {
                    board[i][j] = Random.nextInt(pieceBitmaps.size)
                }
            }
        }
    }

    fun setOnScoreUpdatedListener(listener: (Int) -> Unit) {
        onScoreUpdated = listener
    }

    fun setOnMovesUpdatedListener(listener: (Int) -> Unit) {
        onMovesUpdated = listener
    }

    fun setOnScoreGoalReachedListener(listener: () -> Unit) {
        onScoreGoalReached = listener
    }
}