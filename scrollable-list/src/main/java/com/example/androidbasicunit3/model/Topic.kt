//Android Basic Unit 3 Pathways 2 #Practice: Build a grid
package com.example.androidbasicunit3.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @StringRes val name: Int,
    val availableCourses: Int,
    @DrawableRes val imageRes: Int
)