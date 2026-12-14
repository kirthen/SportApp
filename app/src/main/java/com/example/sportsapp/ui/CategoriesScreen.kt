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
import com.example.sportsapp.data.Categorie

// Écran 1 : la liste des catégories
@Composable
fun CategoriesScreen( // déclare 3 paramètres qu'on recoit
    categories: List<Categorie>,
    onCategorieClick: (Categorie) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn( // liste qui defile
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories, key = { it.id }) { categorie -> // POUR CHAQUE CATEGORIE (key = id)
            CategorieCarte( // appelle la methode
                categorie = categorie,
                onClick = { onCategorieClick(categorie) } // quand tu CLICK, passe a l'écran suivant
            )
        }
    }
}

@Composable
fun CategorieCarte( // declare fonction qui dessine UNE carte avec 3 parametres
    categorie: Categorie,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick), // toute la carte est cliquable
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer, // fond
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer // texte
        )
    ) {
        Row( // LA CATEGORIE DE SPORT en row
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 130.dp)
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = categorie.emoji, fontSize = 56.sp) // emoji
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = categorie.nom,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "${categorie.sports.size} sports",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
