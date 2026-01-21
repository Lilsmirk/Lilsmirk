package com.lilsmirk.snake.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.lilsmirk.snake.R
import com.lilsmirk.snake.model.Difficulty
import com.lilsmirk.snake.ui.MainActivity

class DifficultyFragment : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_difficulty, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val soundManager = (requireActivity() as MainActivity).soundManager
        
        view.findViewById<Button>(R.id.btn_easy).setOnClickListener {
            soundManager.playClickSound()
            navigateToGame(Difficulty.EASY)
        }
        
        view.findViewById<Button>(R.id.btn_medium).setOnClickListener {
            soundManager.playClickSound()
            navigateToGame(Difficulty.MEDIUM)
        }
        
        view.findViewById<Button>(R.id.btn_hard).setOnClickListener {
            soundManager.playClickSound()
            navigateToGame(Difficulty.HARD)
        }
    }
    
    private fun navigateToGame(difficulty: Difficulty) {
        val action = DifficultyFragmentDirections.actionDifficultyToGame(difficulty.ordinal)
        findNavController().navigate(action)
    }
}
