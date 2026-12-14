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
// assertIsDisplayed() = verifie si C'EST VISIBLE


// Tests du contenu des écrans : vérifie que le bon texte s'affiche
class EcranTest {

    @get:Rule
    val regles = createComposeRule() // pour tester l'interface compose

    // Test : l'écran Catégories doit afficher "Sports d'équipe" et "Sports individuels"
    @Test
    fun categories_sontAffichees() {
        regles.setContent { // desine l'interface..
            SportsAppTheme {
                CategoriesScreen(categories = DataSource.categories, onCategorieClick = {})
            }
        }
        regles.onNodeWithText("Sports d'équipe").assertIsDisplayed() // teste
        regles.onNodeWithText("Sports individuels").assertIsDisplayed() // teste
    }

    // Test : l'écran Détail du Football doit afficher le mot "Football"
    @Test
    fun detail_afficheLeSport() {
        regles.setContent { // desine l'interface..
            SportsAppTheme {
                SportDetailScreen(sport = DataSource.categories[0].sports[0])
            }
        }
        regles.onNodeWithText("Football").assertIsDisplayed() // teste
    }
}
