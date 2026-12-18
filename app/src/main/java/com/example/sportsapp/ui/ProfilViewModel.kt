package com.example.sportsapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.sportsapp.data.AppDatabase
import com.example.sportsapp.data.Profil
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

// ViewModel des profils : parle à Room, mechanism derriere les boutons
class ProfilViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).profilDao()

    // R : Read (la liste se met à jour toute seule)
    val profils: Flow<List<Profil>> = dao.tousLesProfils()

    // C : Create ou U : Update
    fun sauvegarder(profil: Profil) {
        viewModelScope.launch {
            if (profil.id == 0) dao.ajouter(profil) else dao.modifier(profil)
        }
    }

    // D : Delete
    fun supprimer(profil: Profil) {
        viewModelScope.launch {
            dao.supprimer(profil)
        }
    }
}
