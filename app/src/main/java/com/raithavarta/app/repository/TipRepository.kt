package com.raithavarta.app.repository

import com.raithavarta.app.data.DummyData
import com.raithavarta.app.database.TipDao
import com.raithavarta.app.database.toEntity
import com.raithavarta.app.model.CropCategory
import com.raithavarta.app.model.FarmingTip
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TipRepository @Inject constructor(
    private val tipDao: TipDao
) {
    val savedTips: Flow<List<FarmingTip>> = tipDao.savedTips().map { rows -> rows.map { it.toModel() } }
    val favoriteTips: Flow<List<FarmingTip>> = tipDao.favoriteTips().map { rows -> rows.map { it.toModel() } }
    val recentTips: Flow<List<FarmingTip>> = tipDao.recentlyViewedTips().map { rows -> rows.map { it.toModel() } }

    fun tips(category: CropCategory): Flow<List<FarmingTip>> {
        val source = flow { emit(DummyData.tips) }
        return combine(source, tipDao.savedTips(), tipDao.favoriteTips()) { tips, saved, liked ->
            val savedIds = saved.map { it.id }.toSet()
            val likedIds = liked.map { it.id }.toSet()
            tips.filter { category == CropCategory.ALL || it.crop == category }
                .map { it.copy(isSaved = it.id in savedIds, isLiked = it.id in likedIds) }
        }
    }

    suspend fun saveTip(tip: FarmingTip) {
        tipDao.upsertTip(tip.toEntity(isSaved = true))
    }

    suspend fun toggleLike(tip: FarmingTip) {
        tipDao.upsertTip(tip.toEntity(isLiked = !tip.isLiked, isSaved = tip.isSaved))
    }

    suspend fun markViewed(tip: FarmingTip) {
        tipDao.upsertTip(tip.toEntity(isLiked = tip.isLiked, isSaved = tip.isSaved))
    }
}
