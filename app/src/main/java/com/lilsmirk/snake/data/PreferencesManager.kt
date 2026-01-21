package com.lilsmirk.snake.data

import android.content.Context
import android.content.SharedPreferences
import com.lilsmirk.snake.model.Difficulty

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    
    companion object {
        private const val PREFS_NAME = "snake_prefs"
        private const val KEY_HIGH_SCORE_EASY = "high_score_easy"
        private const val KEY_HIGH_SCORE_MEDIUM = "high_score_medium"
        private const val KEY_HIGH_SCORE_HARD = "high_score_hard"
        private const val KEY_SOUND_ENABLED = "sound_enabled"
        private const val KEY_MUSIC_ENABLED = "music_enabled"
        private const val KEY_VIBRATION_ENABLED = "vibration_enabled"
    }
    
    fun getHighScore(difficulty: Difficulty): Int {
        return when (difficulty) {
            Difficulty.EASY -> prefs.getInt(KEY_HIGH_SCORE_EASY, 0)
            Difficulty.MEDIUM -> prefs.getInt(KEY_HIGH_SCORE_MEDIUM, 0)
            Difficulty.HARD -> prefs.getInt(KEY_HIGH_SCORE_HARD, 0)
        }
    }
    
    fun setHighScore(difficulty: Difficulty, score: Int) {
        val key = when (difficulty) {
            Difficulty.EASY -> KEY_HIGH_SCORE_EASY
            Difficulty.MEDIUM -> KEY_HIGH_SCORE_MEDIUM
            Difficulty.HARD -> KEY_HIGH_SCORE_HARD
        }
        prefs.edit().putInt(key, score).apply()
    }
    
    fun updateHighScore(difficulty: Difficulty, score: Int): Boolean {
        val currentHighScore = getHighScore(difficulty)
        if (score > currentHighScore) {
            setHighScore(difficulty, score)
            return true
        }
        return false
    }
    
    fun resetHighScores() {
        prefs.edit()
            .putInt(KEY_HIGH_SCORE_EASY, 0)
            .putInt(KEY_HIGH_SCORE_MEDIUM, 0)
            .putInt(KEY_HIGH_SCORE_HARD, 0)
            .apply()
    }
    
    var isSoundEnabled: Boolean
        get() = prefs.getBoolean(KEY_SOUND_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_SOUND_ENABLED, value).apply()
    
    var isMusicEnabled: Boolean
        get() = prefs.getBoolean(KEY_MUSIC_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_MUSIC_ENABLED, value).apply()
    
    var isVibrationEnabled: Boolean
        get() = prefs.getBoolean(KEY_VIBRATION_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_VIBRATION_ENABLED, value).apply()
}
