package com.example.sportsapp

import com.example.sportsapp.data.DataSource
import com.example.sportsapp.ui.SportsViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

// Tests du ViewModel (vérifie que SportsViewModel garde bien ce que l'utilisateur choisit)
class SportsViewModelTest {

    // Test: choisir une catégorie (Sports d'équipe) ->  le uiState doit contenir cette catégorie
    @Test
    fun choisirCategorie_changeLaCategorie() {
        val viewModel = SportsViewModel() // 1) crée nouvelle instance viemodel
        val categorie = DataSource.categories[0] // premiere categorie

        viewModel.choisirCategorie(categorie) // 2) choisit la categorie

        assertEquals(categorie, viewModel.uiState.value.categorieCourante) // 3) l'état contient la categorie ou pas?
    }

    // Test: choisir un sport (Basketball) -> le uiState doit contenir ce sport
    @Test
    fun choisirSport_changeLeSport() {
        val viewModel = SportsViewModel()
        val sport = DataSource.categories[0].sports[1]

        viewModel.choisirSport(sport)

        assertEquals(sport, viewModel.uiState.value.sportCourant)
    }
}
