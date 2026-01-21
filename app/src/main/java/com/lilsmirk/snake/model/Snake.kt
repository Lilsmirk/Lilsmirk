package com.lilsmirk.snake.model

class Snake(startPosition: Position, private val gridSize: Int) {
    private val body = mutableListOf(startPosition)
    var direction = Direction.RIGHT
        private set
    private var nextDirection = Direction.RIGHT
    
    fun getBody(): List<Position> = body.toList()
    
    fun getHead(): Position = body.first()
    
    fun setDirection(newDirection: Direction) {
        if (newDirection != direction.opposite() || body.size == 1) {
            nextDirection = newDirection
        }
    }
    
    fun move(grow: Boolean = false): Boolean {
        direction = nextDirection
        val newHead = getHead() + direction
        
        if (isOutOfBounds(newHead) || isCollision(newHead)) {
            return false
        }
        
        body.add(0, newHead)
        
        if (!grow) {
            body.removeAt(body.size - 1)
        }
        
        return true
    }
    
    fun isCollision(position: Position): Boolean {
        return body.any { it.x == position.x && it.y == position.y }
    }
    
    private fun isOutOfBounds(position: Position): Boolean {
        return position.x < 0 || position.x >= gridSize || 
               position.y < 0 || position.y >= gridSize
    }
    
    fun length(): Int = body.size
}
