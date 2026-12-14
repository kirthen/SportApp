package com.example.sportsapp.ui

import androidx.lifecycle.ViewModel
import com.example.sportsapp.data.Categorie
import com.example.sportsapp.data.Sport
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// ViewModel : gère les données et met à jour le UiState.
class SportsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SportsUiState()) // crée état initial (SportsUiState) MODIFIABLE (privé)
    val uiState: StateFlow<SportsUiState> = _uiState.asStateFlow() // état PUBLIQUE (lecture seule) pour que SportsApp lit les données

    // Choisir une catégorie : on sélectionne aussi son premier sport
    // (utile sur tablette, où le détail est affiché à côté de la liste)
    fun choisirCategorie(categorie: Categorie) {
        _uiState.update {
            it.copy( // fait une copie
                categorieCourante = categorie, // categorie choisi
                sportCourant = categorie.sports.first() // pour tablette (affiche les details directement)
            )
        }
    }

    fun choisirSport(sport: Sport) {
        _uiState.update { it.copy(sportCourant = sport) } // copie de l'état avec le nouveau sport
    }
}
