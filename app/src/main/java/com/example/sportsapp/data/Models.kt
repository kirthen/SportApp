package com.example.sportsapp.data
// data class = classe special
// Un sport (ex. : Football)
data class Sport( // declare propriétés de la classe
    val id: Int, // numero unique
    val nom: String,
    val emoji: String,
    val participants: String,
    val description: String
)

// Une catégorie de sports (ex. : Sports d'équipe)
data class Categorie( // declare
    val id: Int,
    val nom: String,
    val emoji: String,
    val sports: List<Sport>
)
