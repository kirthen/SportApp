package com.example.sportsapp.data

// Un sport (ex. : Football)
data class Sport(
    val id: Int,
    val nom: String,
    val emoji: String,
    val participants: String,
    val description: String
)

// Une catégorie de sports (ex. : Sports d'équipe)
data class Categorie(
    val id: Int,
    val nom: String,
    val emoji: String,
    val sports: List<Sport>
)
