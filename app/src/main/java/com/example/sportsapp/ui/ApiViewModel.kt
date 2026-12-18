package com.example.sportsapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sportsapp.data.Classement
import com.example.sportsapp.data.Equipe
import com.example.sportsapp.data.LnhApi
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.jvm.java
// data management
// Ce que l'écran API affiche
data class ApiUiState(
    val equipes: List<Equipe> = emptyList(),
    val message: String = "Chargement..."
)

// ViewModel de l'API
class ApiViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(ApiUiState())
    val uiState: StateFlow<ApiUiState> = _uiState.asStateFlow()

    init {
        charger() // au démarrage
    }

    // Appel internet
    fun charger() {
        viewModelScope.launch {
            try {
                val classement = LnhApi.service.getClassement() // retrofit
                _uiState.update { it.copy(equipes = classement.standings, message = "") }
            } catch (e: Exception) {
                // Pas d'internet : on lit le fichier JSON
                try {
                    val texte = getApplication<Application>().assets
                        .open("nhl.json").bufferedReader().use { it.readText() }
                    val classement = Gson().fromJson(texte, Classement::class.java)
                    _uiState.update {
                        it.copy(equipes = classement.standings, message = "Données du fichier JSON (hors ligne)")
                    }
                } catch (e2: Exception) {
                    _uiState.update { it.copy(message = "Erreur : pas d'internet") }
                }
            }
        }
    }
}
