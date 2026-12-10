package com.example.sportsapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sportsapp.data.Equipe
import com.example.sportsapp.data.LnhApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Ce que l'écran API affiche
data class ApiUiState(
    val equipes: List<Equipe> = emptyList(),
    val message: String = "Chargement..."
)

// ViewModel de l'API
class ApiViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ApiUiState())
    val uiState: StateFlow<ApiUiState> = _uiState.asStateFlow()

    init {
        charger() // au démarrage
    }

    // Appel internet
    fun charger() {
        viewModelScope.launch {
            try {
                val classement = LnhApi.service.getClassement()
                _uiState.update { it.copy(equipes = classement.standings, message = "") }
            } catch (e: Exception) {
                _uiState.update { it.copy(message = "Erreur : pas d'internet") }
            }
        }
    }
}
