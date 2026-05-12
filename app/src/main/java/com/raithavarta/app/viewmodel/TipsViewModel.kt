package com.raithavarta.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.raithavarta.app.model.CropCategory
import com.raithavarta.app.model.FarmingTip
import com.raithavarta.app.repository.TipRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TipsViewModel @Inject constructor(
    private val repository: TipRepository
) : ViewModel() {
    private val selectedCategory = MutableLiveData(CropCategory.ALL)

    val tips: LiveData<List<FarmingTip>> = selectedCategory.switchMap { category ->
        repository.tips(category).asLiveData()
    }

    val savedTips: LiveData<List<FarmingTip>> = repository.savedTips.asLiveData()

    fun filter(category: CropCategory) {
        selectedCategory.value = category
    }

    fun save(tip: FarmingTip) = viewModelScope.launch {
        repository.saveTip(tip)
    }

    fun like(tip: FarmingTip) = viewModelScope.launch {
        repository.toggleLike(tip)
    }

    fun viewed(tip: FarmingTip) = viewModelScope.launch {
        repository.markViewed(tip)
    }
}
