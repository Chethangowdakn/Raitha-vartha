package com.raithavarta.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DiseaseResult(
    val disease: String,
    val action: String,
    val confidence: Int,
    val prevention: String
)

@HiltViewModel
class AskExpertViewModel @Inject constructor() : ViewModel() {
    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _result = MutableLiveData<DiseaseResult?>()
    val result: LiveData<DiseaseResult?> = _result

    fun analyze() {
        viewModelScope.launch {
            _loading.value = true
            delay(1_100)
            _result.value = DiseaseResult(
                disease = "Leaf Blast",
                action = "Use Tricyclazole spray within 48 hours. Avoid spraying during strong wind.",
                confidence = 87,
                prevention = "Use resistant seed, keep spacing, avoid excess nitrogen, and remove infected leaves early."
            )
            _loading.value = false
        }
    }
}
