package com.lilsmirk.snake.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.lilsmirk.snake.R
import com.lilsmirk.snake.data.PreferencesManager
import com.lilsmirk.snake.utils.SoundManager

class MainActivity : AppCompatActivity() {
    private lateinit var navController: NavController
    lateinit var preferencesManager: PreferencesManager
    lateinit var soundManager: SoundManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        supportActionBar?.hide()
        
        preferencesManager = PreferencesManager(this)
        soundManager = SoundManager(this)
        
        soundManager.isSoundEnabled = preferencesManager.isSoundEnabled
        soundManager.isMusicEnabled = preferencesManager.isMusicEnabled
        soundManager.loadSounds()
        
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
    }
    
    override fun onDestroy() {
        super.onDestroy()
        soundManager.release()
    }
    
    override fun onPause() {
        super.onPause()
        soundManager.pauseBackgroundMusic()
    }
    
    override fun onResume() {
        super.onResume()
        soundManager.resumeBackgroundMusic()
    }
}
