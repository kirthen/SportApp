package com.example.sportsapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.sportsapp.data.DataSource
import com.example.sportsapp.ui.CategoriesScreen
import com.example.sportsapp.ui.SportDetailScreen
import com.example.sportsapp.ui.theme.SportsAppTheme
import org.junit.Rule
import org.junit.Test

// Tests du contenu des écrans : vérifie que le bon texte s'affiche
class EcranTest {

    @get:Rule
    val regles = createComposeRule()

    // Test : l'écran Catégories doit afficher "Sports d'équipe" et "Sports individuels"
    @Test
    fun categories_sontAffichees() {
        regles.setContent {
            SportsAppTheme {
                CategoriesScreen(categories = DataSource.categories, onCategorieClick = {})
            }
        }
        regles.onNodeWithText("Sports d'équipe").assertIsDisplayed()
        regles.onNodeWithText("Sports individuels").assertIsDisplayed()
    }

    // Test : l'écran Détail du Football doit afficher le mot "Football"
    @Test
    fun detail_afficheLeSport() {
        regles.setContent {
            SportsAppTheme {
                SportDetailScreen(sport = DataSource.categories[0].sports[0])
            }
        }
        regles.onNodeWithText("Football").assertIsDisplayed()
    }
}
