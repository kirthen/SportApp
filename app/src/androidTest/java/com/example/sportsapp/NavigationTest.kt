package com.example.sportsapp

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.sportsapp.ui.SportsApp
import com.example.sportsapp.ui.SportsScreen
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
// currentBackStackEntry = l'écran actuel de navigation


// Tests de navigation : vérifie que chaque clic mène au bon écran
class NavigationTest {

    @get:Rule
    val regles = createComposeRule() // pour tester l'interface compose

    private lateinit var navController: TestNavHostController // POUR tester de navigation

    // Avant chaque test : ouvre l'app avec un faux navController qui suit les écrans
    @Before
    fun demarrer() {
        regles.setContent { // desine l'interface..
            navController = TestNavHostController(LocalContext.current) // crée controlleur pour tester
            navController.navigatorProvider.addNavigator(ComposeNavigator()) // ajoute le navigateur compose
            SportsApp(windowSize = WindowWidthSizeClass.Compact, navController = navController) // LANCE l'app en mode telephone
        }
    }

    // Test : au lancement, l'app doit être sur l'écran Catégories
    @Test
    fun demarre_surCategories() {
        assertEquals(SportsScreen.Categories.name, navController.currentBackStackEntry?.destination?.route)
    }

    // Test : cliquer sur "Sports d'équipe" -> on doit arriver sur l'écran Sports
    @Test
    fun clicCategorie_vaAuxSports() {
        regles.onNodeWithText("Sports d'équipe").performClick() // le teste trouve ce TEXTE et clique dessus
        assertEquals(SportsScreen.Sports.name, navController.currentBackStackEntry?.destination?.route)
    }

    // Test : cliquer sur "Profils" -> on doit arriver sur l'écran Profil
    @Test
    fun clicProfils_vaAuxProfils() {
        regles.onNodeWithText("Profils").performClick() // le teste trouve ce TEXTE et clique dessus
        assertEquals(SportsScreen.Profil.name, navController.currentBackStackEntry?.destination?.route)
    }
}
