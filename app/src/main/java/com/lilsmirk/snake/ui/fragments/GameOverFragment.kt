package com.lilsmirk.snake.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.lilsmirk.snake.R
import com.lilsmirk.snake.model.Difficulty
import com.lilsmirk.snake.ui.MainActivity

class GameOverFragment : Fragment() {
    private val args: GameOverFragmentArgs by navArgs()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_game_over, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val soundManager = (requireActivity() as MainActivity).soundManager
        
        view.findViewById<TextView>(R.id.tv_score).text = 
            getString(R.string.game_over_score, args.score)
        
        view.findViewById<TextView>(R.id.tv_high_score).text = 
            getString(R.string.game_over_high_score, args.highScore)
        
        val tvNewHighScore = view.findViewById<TextView>(R.id.tv_new_high_score)
        tvNewHighScore.visibility = if (args.isNewHighScore) View.VISIBLE else View.GONE
        
        view.findViewById<Button>(R.id.btn_play_again).setOnClickListener {
            soundManager.playClickSound()
            val action = GameOverFragmentDirections.actionGameOverToGame(args.difficulty)
            findNavController().navigate(action)
        }
        
        view.findViewById<Button>(R.id.btn_menu).setOnClickListener {
            soundManager.playClickSound()
            findNavController().navigate(R.id.action_game_over_to_menu)
        }
    }
}
