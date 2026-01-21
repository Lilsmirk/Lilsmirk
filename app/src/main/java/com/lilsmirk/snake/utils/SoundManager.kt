package com.lilsmirk.snake.utils

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import android.os.Build

class SoundManager(private val context: Context) {
    private var soundPool: SoundPool? = null
    private var mediaPlayer: MediaPlayer? = null
    
    private var eatSoundId: Int = 0
    private var gameOverSoundId: Int = 0
    private var clickSoundId: Int = 0
    
    var isSoundEnabled = true
    var isMusicEnabled = true
    
    init {
        initSoundPool()
    }
    
    private fun initSoundPool() {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        
        soundPool = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            SoundPool.Builder()
                .setMaxStreams(5)
                .setAudioAttributes(audioAttributes)
                .build()
        } else {
            @Suppress("DEPRECATION")
            SoundPool(5, android.media.AudioManager.STREAM_MUSIC, 0)
        }
    }
    
    fun loadSounds() {
        // In a real app, you would load actual sound files from res/raw/
        // For now, we'll use ToneGenerator for simple beeps
    }
    
    fun playEatSound() {
        if (!isSoundEnabled) return
        playBeep(800, 50)
    }
    
    fun playGameOverSound() {
        if (!isSoundEnabled) return
        playBeep(400, 200)
    }
    
    fun playClickSound() {
        if (!isSoundEnabled) return
        playBeep(600, 30)
    }
    
    private fun playBeep(frequency: Int, duration: Int) {
        Thread {
            try {
                val toneGen = android.media.ToneGenerator(
                    android.media.AudioManager.STREAM_MUSIC,
                    50
                )
                toneGen.startTone(android.media.ToneGenerator.TONE_DTMF_0, duration)
                Thread.sleep(duration.toLong())
                toneGen.release()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
    
    fun startBackgroundMusic() {
        if (!isMusicEnabled) return
        // In a real app, you would play actual music from res/raw/
    }
    
    fun stopBackgroundMusic() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
            it.release()
        }
        mediaPlayer = null
    }
    
    fun pauseBackgroundMusic() {
        mediaPlayer?.pause()
    }
    
    fun resumeBackgroundMusic() {
        if (isMusicEnabled) {
            mediaPlayer?.start()
        }
    }
    
    fun release() {
        soundPool?.release()
        soundPool = null
        stopBackgroundMusic()
    }
}
