package com.raithavarta.app.viewmodel

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferences: SharedPreferences
) : ViewModel() {
    private val _language = MutableLiveData(preferences.getString(KEY_LANGUAGE, "en") ?: "en")
    val language: LiveData<String> = _language

    private val _textSize = MutableLiveData(preferences.getString(KEY_TEXT_SIZE, "Normal") ?: "Normal")
    val textSize: LiveData<String> = _textSize

    private val _darkMode = MutableLiveData(preferences.getBoolean(KEY_DARK_MODE, false))
    val darkMode: LiveData<Boolean> = _darkMode

    fun setLanguage(language: String) {
        preferences.edit { putString(KEY_LANGUAGE, language) }
        _language.value = language
    }

    fun setDarkMode(enabled: Boolean) {
        preferences.edit { putBoolean(KEY_DARK_MODE, enabled) }
        _darkMode.value = enabled
        AppCompatDelegate.setDefaultNightMode(
            if (enabled) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        )
    }

    fun setTextSize(size: String) {
        preferences.edit { putString(KEY_TEXT_SIZE, size) }
        _textSize.value = size
    }

    private companion object {
        const val KEY_LANGUAGE = "language"
        const val KEY_DARK_MODE = "dark_mode"
        const val KEY_TEXT_SIZE = "text_size"
    }
}
