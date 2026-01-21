package com.lilsmirk.snake.ui.views

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import androidx.core.content.ContextCompat
import com.lilsmirk.snake.R
import com.lilsmirk.snake.model.Direction
import com.lilsmirk.snake.model.Food
import com.lilsmirk.snake.model.Position
import com.lilsmirk.snake.model.Snake
import kotlin.math.abs
import kotlin.math.min

class GameView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {
    
    private var gridSize = 20
    private var cellSize = 0f
    private var offsetX = 0f
    private var offsetY = 0f
    
    private var snake: Snake? = null
    private var food: Food? = null
    
    private val backgroundPaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.game_background)
        style = Paint.Style.FILL
    }
    
    private val gridPaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.game_grid)
        style = Paint.Style.STROKE
        strokeWidth = 1f
    }
    
    private val snakeHeadPaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.snake_head)
        style = Paint.Style.FILL
    }
    
    private val snakeBodyPaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.snake_body)
        style = Paint.Style.FILL
    }
    
    private val foodPaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.food)
        style = Paint.Style.FILL
    }
    
    private var onDirectionChange: ((Direction) -> Unit)? = null
    
    private val gestureDetector = GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
        override fun onDown(e: MotionEvent): Boolean = true
        
        override fun onFling(
            e1: MotionEvent?,
            e2: MotionEvent,
            velocityX: Float,
            velocityY: Float
        ): Boolean {
            e1 ?: return false
            
            val diffX = e2.x - e1.x
            val diffY = e2.y - e1.y
            
            if (abs(diffX) > abs(diffY)) {
                if (diffX > 0) {
                    onDirectionChange?.invoke(Direction.RIGHT)
                } else {
                    onDirectionChange?.invoke(Direction.LEFT)
                }
            } else {
                if (diffY > 0) {
                    onDirectionChange?.invoke(Direction.DOWN)
                } else {
                    onDirectionChange?.invoke(Direction.UP)
                }
            }
            
            return true
        }
    })
    
    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        calculateDimensions()
    }
    
    private fun calculateDimensions() {
        val size = min(width, height)
        cellSize = size.toFloat() / gridSize
        offsetX = (width - size) / 2f
        offsetY = (height - size) / 2f
    }
    
    fun setGridSize(size: Int) {
        gridSize = size
        calculateDimensions()
        invalidate()
    }
    
    fun updateGame(newSnake: Snake, newFood: Food) {
        snake = newSnake
        food = newFood
        invalidate()
    }
    
    fun setOnDirectionChangeListener(listener: (Direction) -> Unit) {
        onDirectionChange = listener
    }
    
    override fun onTouchEvent(event: MotionEvent): Boolean {
        return gestureDetector.onTouchEvent(event) || super.onTouchEvent(event)
    }
    
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), backgroundPaint)
        
        drawGrid(canvas)
        drawFood(canvas)
        drawSnake(canvas)
    }
    
    private fun drawGrid(canvas: Canvas) {
        for (i in 0..gridSize) {
            val pos = i * cellSize
            canvas.drawLine(
                offsetX + pos, offsetY,
                offsetX + pos, offsetY + gridSize * cellSize,
                gridPaint
            )
            canvas.drawLine(
                offsetX, offsetY + pos,
                offsetX + gridSize * cellSize, offsetY + pos,
                gridPaint
            )
        }
    }
    
    private fun drawSnake(canvas: Canvas) {
        val currentSnake = snake ?: return
        val body = currentSnake.getBody()
        
        body.forEachIndexed { index, position ->
            val rect = RectF(
                offsetX + position.x * cellSize + 2,
                offsetY + position.y * cellSize + 2,
                offsetX + (position.x + 1) * cellSize - 2,
                offsetY + (position.y + 1) * cellSize - 2
            )
            
            val paint = if (index == 0) snakeHeadPaint else snakeBodyPaint
            canvas.drawRoundRect(rect, 8f, 8f, paint)
        }
    }
    
    private fun drawFood(canvas: Canvas) {
        val currentFood = food ?: return
        val position = currentFood.position
        
        val rect = RectF(
            offsetX + position.x * cellSize + 4,
            offsetY + position.y * cellSize + 4,
            offsetX + (position.x + 1) * cellSize - 4,
            offsetY + (position.y + 1) * cellSize - 4
        )
        
        canvas.drawOval(rect, foodPaint)
    }
}
