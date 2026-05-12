package com.raithavarta.app.model

import androidx.annotation.DrawableRes

data class SuccessStory(
    val id: Int,
    val farmerName: String,
    val district: String,
    val crop: String,
    val problem: String,
    val solution: String,
    val yieldIncreasePercent: Int,
    @DrawableRes val photoRes: Int
)
