package com.raithavarta.app.model

import androidx.annotation.DrawableRes

data class FarmingTip(
    val id: Int,
    val crop: CropCategory,
    val cropName: String,
    val pestName: String,
    val actionTip: String,
    val kannadaTip: String,
    val bestTime: String,
    val district: String,
    val soilType: String,
    @DrawableRes val imageRes: Int,
    val weatherSuitable: Boolean = true,
    val isLiked: Boolean = false,
    val isSaved: Boolean = false
)
