package com.example.sportsapp.ui

import com.example.sportsapp.data.Categorie
import com.example.sportsapp.data.DataSource
import com.example.sportsapp.data.Sport

// everything interface needs to know
data class SportsUiState(
    val categories: List<Categorie> = DataSource.categories,
    val categorieCourante: Categorie? = null,
    val sportCourant: Sport? = null
)
