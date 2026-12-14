package com.example.sportsapp.ui

import com.example.sportsapp.data.Categorie
import com.example.sportsapp.data.DataSource
import com.example.sportsapp.data.Sport

// l'état de l'écran par défaut
data class SportsUiState( // declare propriétés de la classe
    val categories: List<Categorie> = DataSource.categories,
    val categorieCourante: Categorie? = null,
    val sportCourant: Sport? = null
)
