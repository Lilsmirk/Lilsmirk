package com.lilsmirk.snake.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.lilsmirk.snake.R
import com.lilsmirk.snake.ui.MainActivity

class MenuFragment : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val soundManager = (requireActivity() as MainActivity).soundManager
        
        view.findViewById<Button>(R.id.btn_play).setOnClickListener {
            soundManager.playClickSound()
            findNavController().navigate(R.id.action_menu_to_difficulty)
        }
        
        view.findViewById<Button>(R.id.btn_high_scores).setOnClickListener {
            soundManager.playClickSound()
            findNavController().navigate(R.id.action_menu_to_high_scores)
        }
        
        view.findViewById<Button>(R.id.btn_settings).setOnClickListener {
            soundManager.playClickSound()
            findNavController().navigate(R.id.action_menu_to_settings)
        }
    }
}
