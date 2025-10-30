package br.com.yasminmiguez.gamesplaystation.models

import androidx.annotation.DrawableRes

data class Game (
    val title: String,
    @DrawableRes val imageId: Int,
)