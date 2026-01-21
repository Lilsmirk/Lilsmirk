package com.lilsmirk.snake.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lilsmirk.snake.model.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    private val _gameState = MutableLiveData<GameState>(GameState.NOT_STARTED)
    val gameState: LiveData<GameState> = _gameState
    
    private val _score = MutableLiveData(0)
    val score: LiveData<Int> = _score
    
    private val _snake = MutableLiveData<Snake>()
    val snake: LiveData<Snake> = _snake
    
    private val _food = MutableLiveData<Food>()
    val food: LiveData<Food> = _food
    
    private val _isNewHighScore = MutableLiveData(false)
    val isNewHighScore: LiveData<Boolean> = _isNewHighScore
    
    private var gameLoopJob: Job? = null
    private var currentDifficulty = Difficulty.MEDIUM
    
    fun startGame(difficulty: Difficulty) {
        currentDifficulty = difficulty
        val gridSize = difficulty.gridSize
        val startPosition = Position(gridSize / 2, gridSize / 2)
        
        val newSnake = Snake(startPosition, gridSize)
        val newFood = Food(gridSize)
        newFood.spawn(newSnake)
        
        _snake.value = newSnake
        _food.value = newFood
        _score.value = 0
        _isNewHighScore.value = false
        _gameState.value = GameState.PLAYING
        
        startGameLoop()
    }
    
    fun pauseGame() {
        if (_gameState.value == GameState.PLAYING) {
            _gameState.value = GameState.PAUSED
            gameLoopJob?.cancel()
        }
    }
    
    fun resumeGame() {
        if (_gameState.value == GameState.PAUSED) {
            _gameState.value = GameState.PLAYING
            startGameLoop()
        }
    }
    
    fun changeDirection(direction: Direction) {
        _snake.value?.setDirection(direction)
    }
    
    fun getDifficulty(): Difficulty = currentDifficulty
    
    private fun startGameLoop() {
        gameLoopJob?.cancel()
        gameLoopJob = viewModelScope.launch {
            while (_gameState.value == GameState.PLAYING) {
                delay(currentDifficulty.speed)
                updateGame()
            }
        }
    }
    
    private fun updateGame() {
        val snake = _snake.value ?: return
        val food = _food.value ?: return
        
        val headPosition = snake.getHead()
        val foodPosition = food.position
        val willEatFood = (headPosition + snake.direction).let { 
            it.x == foodPosition.x && it.y == foodPosition.y 
        }
        
        val moved = snake.move(willEatFood)
        
        if (!moved) {
            gameOver()
            return
        }
        
        if (willEatFood) {
            _score.value = (_score.value ?: 0) + 10
            food.spawn(snake)
            _food.value = food
        }
        
        _snake.value = snake
    }
    
    private fun gameOver() {
        _gameState.value = GameState.GAME_OVER
        gameLoopJob?.cancel()
    }
    
    fun setNewHighScore(isNew: Boolean) {
        _isNewHighScore.value = isNew
    }
    
    override fun onCleared() {
        super.onCleared()
        gameLoopJob?.cancel()
    }
}
