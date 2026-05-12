package com.raithavarta.app.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.raithavarta.app.model.CropCategory
import com.raithavarta.app.model.FarmingTip

@Entity(tableName = "tips")
data class TipEntity(
    @PrimaryKey val id: Int,
    val crop: String,
    val cropName: String,
    val pestName: String,
    val actionTip: String,
    val kannadaTip: String,
    val bestTime: String,
    val district: String,
    val soilType: String,
    val imageRes: Int,
    val weatherSuitable: Boolean,
    val isLiked: Boolean,
    val isSaved: Boolean,
    val viewedAt: Long
) {
    fun toModel(): FarmingTip = FarmingTip(
        id = id,
        crop = CropCategory.valueOf(crop),
        cropName = cropName,
        pestName = pestName,
        actionTip = actionTip,
        kannadaTip = kannadaTip,
        bestTime = bestTime,
        district = district,
        soilType = soilType,
        imageRes = imageRes,
        weatherSuitable = weatherSuitable,
        isLiked = isLiked,
        isSaved = isSaved
    )
}

fun FarmingTip.toEntity(
    isLiked: Boolean = this.isLiked,
    isSaved: Boolean = this.isSaved,
    viewedAt: Long = System.currentTimeMillis()
): TipEntity = TipEntity(
    id = id,
    crop = crop.name,
    cropName = cropName,
    pestName = pestName,
    actionTip = actionTip,
    kannadaTip = kannadaTip,
    bestTime = bestTime,
    district = district,
    soilType = soilType,
    imageRes = imageRes,
    weatherSuitable = weatherSuitable,
    isLiked = isLiked,
    isSaved = isSaved,
    viewedAt = viewedAt
)
