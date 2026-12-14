package com.example.sportsapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.sportsapp.data.AppDatabase
import com.example.sportsapp.data.Profil
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
// gère les données et met à jour le UiState


// ViewModel des profils : parle à Room
class ProfilViewModel(application: Application) : AndroidViewModel(application) { // pour accéder base de données

    private val dao = AppDatabase.getDatabase(application).profilDao() // prend Dao de la base de donnée

    // R : Read (la liste se met à jour toute seule)
    val profils: Flow<List<Profil>> = dao.tousLesProfils() // remplace le ui State avec la liste des profils directe sur l'écran

    // C : Create ou U : Update
    fun sauvegarder(profil: Profil) {
        viewModelScope.launch { // en arriere plan
              // nouveau profil        // ajouter             // sinon modifier
            if (profil.id == 0) dao.ajouter(profil) else dao.modifier(profil)
        }
    }

    // D : Delete
    fun supprimer(profil: Profil) {
        viewModelScope.launch { // en arriere plan (pour faire modification en base de donnée)
            dao.supprimer(profil)
        }
    }
}
