package com.raithavarta.app.repository

import com.raithavarta.app.data.DummyData
import com.raithavarta.app.model.SuccessStory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StoryRepository @Inject constructor() {
    fun stories(): Flow<List<SuccessStory>> = flow { emit(DummyData.stories) }
}
