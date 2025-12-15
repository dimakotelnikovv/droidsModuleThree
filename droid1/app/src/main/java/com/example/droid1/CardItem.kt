package com.example.droid1

import androidx.annotation.DrawableRes

data class CardItem (
    val title: String,
    val description: String,
    @DrawableRes val imageResId: Int
)