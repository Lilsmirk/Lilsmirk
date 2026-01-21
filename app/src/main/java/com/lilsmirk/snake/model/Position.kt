package com.lilsmirk.snake.model

data class Position(val x: Int, val y: Int) {
    operator fun plus(direction: Direction): Position {
        return Position(x + direction.dx, y + direction.dy)
    }
    
    fun equals(other: Position): Boolean {
        return x == other.x && y == other.y
    }
}
