package com.lilsmirk.snake.model

import kotlin.random.Random

class Food(private val gridSize: Int) {
    var position: Position = Position(0, 0)
        private set
    
    fun spawn(snake: Snake) {
        var newPosition: Position
        do {
            newPosition = Position(
                Random.nextInt(gridSize),
                Random.nextInt(gridSize)
            )
        } while (snake.isCollision(newPosition))
        
        position = newPosition
    }
}
