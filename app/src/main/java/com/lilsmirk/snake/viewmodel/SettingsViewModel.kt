package com.lilsmirk.snake.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.lilsmirk.snake.data.PreferencesManager

class SettingsViewModel : ViewModel() {
    private lateinit var preferencesManager: PreferencesManager
    
    private val _isSoundEnabled = MutableLiveData<Boolean>()
    val isSoundEnabled: LiveData<Boolean> = _isSoundEnabled
    
    private val _isMusicEnabled = MutableLiveData<Boolean>()
    val isMusicEnabled: LiveData<Boolean> = _isMusicEnabled
    
    private val _isVibrationEnabled = MutableLiveData<Boolean>()
    val isVibrationEnabled: LiveData<Boolean> = _isVibrationEnabled
    
    fun init(prefsManager: PreferencesManager) {
        preferencesManager = prefsManager
        loadSettings()
    }
    
    private fun loadSettings() {
        _isSoundEnabled.value = preferencesManager.isSoundEnabled
        _isMusicEnabled.value = preferencesManager.isMusicEnabled
        _isVibrationEnabled.value = preferencesManager.isVibrationEnabled
    }
    
    fun toggleSound() {
        val newValue = !(_isSoundEnabled.value ?: true)
        _isSoundEnabled.value = newValue
        preferencesManager.isSoundEnabled = newValue
    }
    
    fun toggleMusic() {
        val newValue = !(_isMusicEnabled.value ?: true)
        _isMusicEnabled.value = newValue
        preferencesManager.isMusicEnabled = newValue
    }
    
    fun toggleVibration() {
        val newValue = !(_isVibrationEnabled.value ?: true)
        _isVibrationEnabled.value = newValue
        preferencesManager.isVibrationEnabled = newValue
    }
}
