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
import kotlin.math.abs
import kotlin.random.Random

class SnakeGameView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private var snakePoints = mutableListOf<Pair<Int, Int>>()
    private var foodPoint = Pair(0, 0)
    private var direction = Direction.RIGHT
    private val handler = Handler(Looper.getMainLooper())
    private var score = 0
    private val snakeSpeed = 300L
    private val gridSize = 60 // Adjusted for better visibility

    private val snakeBitmap: Bitmap?
    private val foodBitmap: Bitmap?

    private var onGameOver: (() -> Unit)? = null
    private var onScoreUpdated: ((Int) -> Unit)? = null
    private var onGameWon: (() -> Unit)? = null

    private var isGameInitialized = false

    private val gameRunnable = object : Runnable {
        override fun run() {
            move()
            invalidate()
            handler.postDelayed(this, snakeSpeed)
        }
    }

    init {
        isFocusable = true
        snakeBitmap = BitmapFactory.decodeResource(resources, R.drawable.trashbin)
        foodBitmap = BitmapFactory.decodeResource(resources, R.drawable.garbage)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (!isGameInitialized && w > 0 && h > 0) {
            isGameInitialized = true
            startNewGame()
        }
    }

    fun startNewGame() {
        handler.removeCallbacks(gameRunnable)
        snakePoints.clear()
        val startX = (width / gridSize) / 2
        val startY = (height / gridSize) / 2
        snakePoints.add(Pair(startX, startY))
        placeFood()
        score = 0
        onScoreUpdated?.invoke(score)
        direction = Direction.RIGHT
        handler.postDelayed(gameRunnable, snakeSpeed)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (!isGameInitialized) return

        drawSnake(canvas)
        drawFood(canvas)
    }

    private fun drawSnake(canvas: Canvas) {
        snakeBitmap?.let { bmp ->
            snakePoints.forEach { point ->
                val destRect = Rect(
                    point.first * gridSize,
                    point.second * gridSize,
                    (point.first + 1) * gridSize,
                    (point.second + 1) * gridSize
                )
                canvas.drawBitmap(bmp, null, destRect, null)
            }
        }
    }

    private fun drawFood(canvas: Canvas) {
        foodBitmap?.let { bmp ->
            val destRect = Rect(
                foodPoint.first * gridSize,
                foodPoint.second * gridSize,
                (foodPoint.first + 1) * gridSize,
                (foodPoint.second + 1) * gridSize
            )
            canvas.drawBitmap(bmp, null, destRect, null)
        }
    }

    private fun move() {
        if (snakePoints.isEmpty()) return
        val head = snakePoints.first()
        val newHead = when (direction) {
            Direction.UP -> Pair(head.first, head.second - 1)
            Direction.DOWN -> Pair(head.first, head.second + 1)
            Direction.LEFT -> Pair(head.first - 1, head.second)
            Direction.RIGHT -> Pair(head.first + 1, head.second)
        }

        if (newHead.first < 0 || newHead.first >= width / gridSize || newHead.second < 0 || newHead.second >= height / gridSize || snakePoints.contains(newHead)) {
            handler.removeCallbacks(gameRunnable)
            onGameOver?.invoke()
            return
        }

        snakePoints.add(0, newHead)

        if (newHead == foodPoint) {
            score++
            onScoreUpdated?.invoke(score)
            if (score >= 10) { // Win condition
                onGameWon?.invoke()
                handler.removeCallbacks(gameRunnable)
            } else {
                placeFood()
            }
        } else {
            snakePoints.removeLast()
        }
    }

    private fun placeFood() {
        val numHorizontalCells = width / gridSize
        val numVerticalCells = height / gridSize
        if (numHorizontalCells == 0 || numVerticalCells == 0) return

        var newFoodPoint: Pair<Int, Int>
        do {
            newFoodPoint = Pair(Random.nextInt(numHorizontalCells), Random.nextInt(numVerticalCells))
        } while (snakePoints.contains(newFoodPoint))
        foodPoint = newFoodPoint
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            if (snakePoints.isEmpty()) return true
            val touchX = event.x
            val touchY = event.y

            val head = snakePoints.first()
            val headX = head.first * gridSize + gridSize / 2
            val headY = head.second * gridSize + gridSize / 2

            val dx = touchX - headX
            val dy = touchY - headY

            val newDirection = if (abs(dx) > abs(dy)) {
                if (dx > 0) Direction.RIGHT else Direction.LEFT
            } else {
                if (dy > 0) Direction.DOWN else Direction.UP
            }

            // Prevent the snake from reversing on itself
            if ((direction == Direction.UP && newDirection != Direction.DOWN) ||
                (direction == Direction.DOWN && newDirection != Direction.UP) ||
                (direction == Direction.LEFT && newDirection != Direction.RIGHT) ||
                (direction == Direction.RIGHT && newDirection != Direction.LEFT)) {
                direction = newDirection
            }
        }
        return true
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        handler.removeCallbacks(gameRunnable) // Clean up to prevent memory leaks
    }

    fun setOnGameOverListener(listener: () -> Unit) {
        onGameOver = listener
    }

    fun setOnScoreUpdatedListener(listener: (Int) -> Unit) {
        onScoreUpdated = listener
    }

    fun setOnGameWonListener(listener: () -> Unit) {
        onGameWon = listener
    }

    enum class Direction {
        UP, DOWN, LEFT, RIGHT
    }
}
