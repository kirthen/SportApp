package com.example.sportsapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sportsapp.data.Sport

// Écran 3 : le détail d'un sport
@Composable
fun SportDetailScreen( // déclare 2 paramètres qu'on recoit
    sport: Sport,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState()) // si texte trop longue, permet de defiler
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally // toute est centré
    ) {
        Text(text = sport.emoji, fontSize = 96.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = sport.nom,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Participants : ${sport.participants}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = sport.description,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
