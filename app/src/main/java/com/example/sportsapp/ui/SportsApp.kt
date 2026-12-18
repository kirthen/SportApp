package com.example.sportsapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Les cinq écrans de l'application (les noms servent de routes)
enum class SportsScreen {
    Categories,
    Sports,
    Detail,
    Profil, // Room
    Api     // API
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SportsApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    // state of viewmodel
    viewModel: SportsViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {

    val uiState by viewModel.uiState.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val routeCourante = backStackEntry?.destination?.route ?: SportsScreen.Categories.name
    val peutRetourner = navController.previousBackStackEntry != null

    // Tablette = écran large (Expanded) : liste et détail côte à côte
    val estTablette = windowSize == WindowWidthSizeClass.Expanded

    val titre = when (routeCourante) {
        SportsScreen.Sports.name -> uiState.categorieCourante?.nom ?: "Sports"
        SportsScreen.Detail.name -> "Détail du sport"
        SportsScreen.Profil.name -> "Profils"
        SportsScreen.Api.name -> "Classement LNH"
        else -> "Mes sports"
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = titre) },
                navigationIcon = {
                    if (peutRetourner) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Retour"
                            )
                        }
                    }
                },
                // Boutons Profils / LNH (seulement sur l'accueil)
                actions = {
                    if (routeCourante == SportsScreen.Categories.name) {
                        TextButton(onClick = { navController.navigate(SportsScreen.Profil.name) }) {
                            Text("Profils", color = MaterialTheme.colorScheme.onPrimary)
                        }
                        TextButton(onClick = { navController.navigate(SportsScreen.Api.name) }) {
                            Text("LNH", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        // shows routes/ the corresponding screens
        NavHost(
            navController = navController,
            startDestination = SportsScreen.Categories.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Écran 1 : les catégories
            composable(route = SportsScreen.Categories.name) {
                CategoriesScreen(
                    categories = uiState.categories,
                    onCategorieClick = { categorie ->
                        viewModel.choisirCategorie(categorie)
                        navController.navigate(SportsScreen.Sports.name)
                    }
                )
            }

            // Écran 2 : les sports de la catégorie
            composable(route = SportsScreen.Sports.name) {
                val categorie = uiState.categorieCourante
                if (categorie != null) {
                    if (estTablette) {
                        // Tablette : le détail s'affiche à côté, pas de 3e écran
                        SportsListAndDetailScreen(
                            sports = categorie.sports,
                            sportCourant = uiState.sportCourant,
                            onSportClick = { sport -> viewModel.choisirSport(sport) }
                        )
                    } else {
                        // Téléphone : on navigue vers l'écran de détail
                        SportsListScreen(
                            sports = categorie.sports,
                            onSportClick = { sport ->
                                viewModel.choisirSport(sport)
                                navController.navigate(SportsScreen.Detail.name)
                            }
                        )
                    }
                }
            }

            // Écran 3 : le détail d'un sport (téléphone)
            composable(route = SportsScreen.Detail.name) {
                val sport = uiState.sportCourant
                if (sport != null) {
                    SportDetailScreen(sport = sport)
                }
            }

            // Écran 4 : les profils (Room)
            composable(route = SportsScreen.Profil.name) {
                ProfilScreen()
            }

            // Écran 5 : le classement LNH (API)
            composable(route = SportsScreen.Api.name) {
                ApiScreen()
            }
        }
    }
}
