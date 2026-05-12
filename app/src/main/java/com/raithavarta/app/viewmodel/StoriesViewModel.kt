package com.raithavarta.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.raithavarta.app.model.SuccessStory
import com.raithavarta.app.repository.StoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class StoriesViewModel @Inject constructor(
    repository: StoryRepository
) : ViewModel() {
    val stories: LiveData<List<SuccessStory>> = repository.stories().asLiveData()
}
