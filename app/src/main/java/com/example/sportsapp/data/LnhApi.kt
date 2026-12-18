package com.example.sportsapp.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// DONNÉES REÇUES (JSON) CONVERTI EN CLASSE KOTLIN
data class NomEquipe(val default: String) // "teamName": { "default": "..." }

data class Equipe(
    val teamName: NomEquipe,
    val points: Int,
    val wins: Int,
    val losses: Int
)

data class Classement(val standings: List<Equipe>) // la liste des équipes

// REQUÊTE
interface LnhService {
    @GET("standings/now") // https://api-web.nhle.com/v1/standings/now
    suspend fun getClassement(): Classement // used by application for the list
}

// RETROFIT
object LnhApi {
    val service: LnhService = Retrofit.Builder()
        .baseUrl("https://api-web.nhle.com/v1/") // API publique de la LNH (pas de clé)
        .addConverterFactory(GsonConverterFactory.create()) // JSON -> Kotlin
        .build()
        .create(LnhService::class.java)
}
