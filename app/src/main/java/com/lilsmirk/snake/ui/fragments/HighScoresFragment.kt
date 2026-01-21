package com.lilsmirk.snake.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.lilsmirk.snake.R
import com.lilsmirk.snake.model.Difficulty
import com.lilsmirk.snake.ui.MainActivity

class HighScoresFragment : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_high_scores, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val mainActivity = requireActivity() as MainActivity
        val prefsManager = mainActivity.preferencesManager
        val soundManager = mainActivity.soundManager
        
        updateScores(view, prefsManager)
        
        view.findViewById<Button>(R.id.btn_reset).setOnClickListener {
            soundManager.playClickSound()
            prefsManager.resetHighScores()
            updateScores(view, prefsManager)
        }
        
        view.findViewById<Button>(R.id.btn_back).setOnClickListener {
            soundManager.playClickSound()
            findNavController().navigateUp()
        }
    }
    
    private fun updateScores(view: View, prefsManager: com.lilsmirk.snake.data.PreferencesManager) {
        val easyScore = prefsManager.getHighScore(Difficulty.EASY)
        val mediumScore = prefsManager.getHighScore(Difficulty.MEDIUM)
        val hardScore = prefsManager.getHighScore(Difficulty.HARD)
        
        view.findViewById<TextView>(R.id.tv_easy).text = 
            getString(R.string.high_scores_easy, easyScore)
        
        view.findViewById<TextView>(R.id.tv_medium).text = 
            getString(R.string.high_scores_medium, mediumScore)
        
        view.findViewById<TextView>(R.id.tv_hard).text = 
            getString(R.string.high_scores_hard, hardScore)
    }
}
