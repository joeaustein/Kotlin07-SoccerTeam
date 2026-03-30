package com.example.kotlin07_soccerteam.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class SoccerTeam(
    val nome: String,
    val city: String,
    val state: String,
    val imageResId: Int
) : Parcelable