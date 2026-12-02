package com.example.sportsapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sportsapp.data.Sport

// Écran 2 : la liste des sports d'une catégorie
@Composable
fun SportsListScreen(
    sports: List<Sport>,
    onSportClick: (Sport) -> Unit,
    modifier: Modifier = Modifier,
    sportSelectionne: Sport? = null
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(sports, key = { it.id }) { sport ->
            SportCarte(
                sport = sport,
                estSelectionne = sport == sportSelectionne,
                onClick = { onSportClick(sport) }
            )
        }
    }
}

// Mise en page tablette : la liste à gauche, le détail à droite
@Composable
fun SportsListAndDetailScreen(
    sports: List<Sport>,
    sportCourant: Sport?,
    onSportClick: (Sport) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        SportsListScreen(
            sports = sports,
            onSportClick = onSportClick,
            sportSelectionne = sportCourant,
            modifier = Modifier.weight(1f)
        )
        if (sportCourant != null) {
            SportDetailScreen(
                sport = sportCourant,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun SportCarte(
    sport: Sport,
    estSelectionne: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (estSelectionne) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 130.dp)
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = sport.emoji, fontSize = 56.sp)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = sport.nom,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = sport.participants,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
