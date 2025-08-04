//Android Basic Unit 3 Pathways 2 #Add a scrollable list
package com.example.androidbasicunit3.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Affirmation(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
