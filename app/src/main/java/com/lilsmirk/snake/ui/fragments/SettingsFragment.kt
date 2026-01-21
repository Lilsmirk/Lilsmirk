package com.lilsmirk.snake.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.switchmaterial.SwitchMaterial
import com.lilsmirk.snake.R
import com.lilsmirk.snake.ui.MainActivity
import com.lilsmirk.snake.viewmodel.SettingsViewModel

class SettingsFragment : Fragment() {
    private val viewModel: SettingsViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_settings, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val mainActivity = requireActivity() as MainActivity
        viewModel.init(mainActivity.preferencesManager)
        
        val switchSound = view.findViewById<SwitchMaterial>(R.id.switch_sound)
        val switchMusic = view.findViewById<SwitchMaterial>(R.id.switch_music)
        val switchVibration = view.findViewById<SwitchMaterial>(R.id.switch_vibration)
        
        viewModel.isSoundEnabled.observe(viewLifecycleOwner) { enabled ->
            switchSound.isChecked = enabled
            mainActivity.soundManager.isSoundEnabled = enabled
        }
        
        viewModel.isMusicEnabled.observe(viewLifecycleOwner) { enabled ->
            switchMusic.isChecked = enabled
            mainActivity.soundManager.isMusicEnabled = enabled
            if (enabled) {
                mainActivity.soundManager.resumeBackgroundMusic()
            } else {
                mainActivity.soundManager.pauseBackgroundMusic()
            }
        }
        
        viewModel.isVibrationEnabled.observe(viewLifecycleOwner) { enabled ->
            switchVibration.isChecked = enabled
        }
        
        switchSound.setOnCheckedChangeListener { _, _ ->
            mainActivity.soundManager.playClickSound()
            viewModel.toggleSound()
        }
        
        switchMusic.setOnCheckedChangeListener { _, _ ->
            viewModel.toggleMusic()
        }
        
        switchVibration.setOnCheckedChangeListener { _, _ ->
            mainActivity.soundManager.playClickSound()
            viewModel.toggleVibration()
        }
        
        view.findViewById<Button>(R.id.btn_back).setOnClickListener {
            mainActivity.soundManager.playClickSound()
            findNavController().navigateUp()
        }
    }
}
