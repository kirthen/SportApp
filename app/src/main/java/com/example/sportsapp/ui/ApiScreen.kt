package com.example.sportsapp.ui

// composable() : définit un écran et son contenu quand on navigue vers sa route.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// Écran 5 : classement LNH (API)
@Composable
fun ApiScreen(
    modifier: Modifier = Modifier,
    viewModel: ApiViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState() // écoute l'état ((chaque changement redessine))

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Titre + bouton
        Text("Données en direct de l'API LNH", style = MaterialTheme.typography.titleMedium)
        Button(onClick = { viewModel.charger() }) {
            Text("Actualiser")
        }

        // Chargement / erreur
        if (uiState.message.isNotEmpty()) {
            Text(uiState.message)
        }

        // Liste des équipes
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(uiState.equipes) { index, equipe -> // comme un "for"
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "${index + 1}. ${equipe.teamName.default}",
                            modifier = Modifier.weight(1f)
                        )
                        Text("${equipe.points} pts (${equipe.wins}V-${equipe.losses}D)")
                    }
                }
            }
        }
    }
}
