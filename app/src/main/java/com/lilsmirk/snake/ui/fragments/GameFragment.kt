package com.lilsmirk.snake.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.lilsmirk.snake.R
import com.lilsmirk.snake.model.Difficulty
import com.lilsmirk.snake.model.Direction
import com.lilsmirk.snake.model.GameState
import com.lilsmirk.snake.ui.MainActivity
import com.lilsmirk.snake.ui.views.GameView
import com.lilsmirk.snake.viewmodel.GameViewModel

class GameFragment : Fragment() {
    private val args: GameFragmentArgs by navArgs()
    private val viewModel: GameViewModel by viewModels()
    
    private lateinit var gameView: GameView
    private lateinit var tvScore: TextView
    private lateinit var btnPause: Button
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_game, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        gameView = view.findViewById(R.id.game_view)
        tvScore = view.findViewById(R.id.tv_score)
        btnPause = view.findViewById(R.id.btn_pause)
        
        val difficulty = Difficulty.fromOrdinal(args.difficulty)
        gameView.setGridSize(difficulty.gridSize)
        
        val soundManager = (requireActivity() as MainActivity).soundManager
        soundManager.startBackgroundMusic()
        
        setupControls(view, soundManager)
        setupObservers(difficulty, soundManager)
        
        viewModel.startGame(difficulty)
    }
    
    private fun setupControls(view: View, soundManager: com.lilsmirk.snake.utils.SoundManager) {
        view.findViewById<Button>(R.id.btn_up).setOnClickListener {
            viewModel.changeDirection(Direction.UP)
        }
        
        view.findViewById<Button>(R.id.btn_down).setOnClickListener {
            viewModel.changeDirection(Direction.DOWN)
        }
        
        view.findViewById<Button>(R.id.btn_left).setOnClickListener {
            viewModel.changeDirection(Direction.LEFT)
        }
        
        view.findViewById<Button>(R.id.btn_right).setOnClickListener {
            viewModel.changeDirection(Direction.RIGHT)
        }
        
        gameView.setOnDirectionChangeListener { direction ->
            viewModel.changeDirection(direction)
        }
        
        btnPause.setOnClickListener {
            soundManager.playClickSound()
            when (viewModel.gameState.value) {
                GameState.PLAYING -> viewModel.pauseGame()
                GameState.PAUSED -> viewModel.resumeGame()
                else -> {}
            }
        }
    }
    
    private fun setupObservers(difficulty: Difficulty, soundManager: com.lilsmirk.snake.utils.SoundManager) {
        viewModel.score.observe(viewLifecycleOwner) { score ->
            tvScore.text = getString(R.string.game_score, score)
        }
        
        viewModel.gameState.observe(viewLifecycleOwner) { state ->
            when (state) {
                GameState.PLAYING -> {
                    btnPause.text = getString(R.string.game_pause)
                }
                GameState.PAUSED -> {
                    btnPause.text = getString(R.string.game_resume)
                }
                GameState.GAME_OVER -> {
                    soundManager.playGameOverSound()
                    soundManager.stopBackgroundMusic()
                    handleGameOver(difficulty)
                }
                else -> {}
            }
        }
        
        var previousScore = 0
        viewModel.snake.observe(viewLifecycleOwner) { snake ->
            val food = viewModel.food.value ?: return@observe
            gameView.updateGame(snake, food)
            
            val currentScore = viewModel.score.value ?: 0
            if (currentScore > previousScore) {
                soundManager.playEatSound()
                previousScore = currentScore
            }
        }
    }
    
    private fun handleGameOver(difficulty: Difficulty) {
        val score = viewModel.score.value ?: 0
        val prefsManager = (requireActivity() as MainActivity).preferencesManager
        val isNewHighScore = prefsManager.updateHighScore(difficulty, score)
        val highScore = prefsManager.getHighScore(difficulty)
        
        viewModel.setNewHighScore(isNewHighScore)
        
        val action = GameFragmentDirections.actionGameToGameOver(
            score = score,
            highScore = highScore,
            isNewHighScore = isNewHighScore,
            difficulty = difficulty.ordinal
        )
        findNavController().navigate(action)
    }
    
    override fun onPause() {
        super.onPause()
        if (viewModel.gameState.value == GameState.PLAYING) {
            viewModel.pauseGame()
        }
    }
}
