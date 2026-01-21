package com.lilsmirk.snake.model

enum class Difficulty(val speed: Long, val gridSize: Int) {
    EASY(200L, 15),
    MEDIUM(150L, 20),
    HARD(100L, 25);
    
    companion object {
        fun fromOrdinal(ordinal: Int): Difficulty {
            return values().getOrNull(ordinal) ?: MEDIUM
        }
    }
}
