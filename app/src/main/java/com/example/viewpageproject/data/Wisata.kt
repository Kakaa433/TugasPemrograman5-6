package com.example.myapplication.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Wisata(
    val id: Int,
    @StringRes val nameResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)