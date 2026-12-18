package com.example.sportsapp.ui

import androidx.lifecycle.ViewModel
import com.example.sportsapp.data.Categorie
import com.example.sportsapp.data.Sport
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// utiliser et modifier l'état
class SportsViewModel : ViewModel() {

    // state que viewmoddel modifie
    private val _uiState = MutableStateFlow(SportsUiState())

    // public state
    val uiState: StateFlow<SportsUiState> = _uiState.asStateFlow()

    // Choisir une catégorie : on sélectionne aussi son premier sport
    // (utile sur tablette, où le détail est affiché à côté de la liste)
    fun choisirCategorie(categorie: Categorie) {
        _uiState.update {
            it.copy(
                categorieCourante = categorie,
                sportCourant = categorie.sports.first()
            )
        }
    }

    fun choisirSport(sport: Sport) {
        _uiState.update { it.copy(sportCourant = sport) }
    }
}
