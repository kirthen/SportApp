package com.example.sportsapp.data

// LnhApi.kt : récupère le classement de la LNH et le convertit en objets Kotlin.

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// DONNÉES REÇUES (JSON) (declare la forme du JSON recu et l'adresse à appeler, PUIS fabrique RETROFIT

data class NomEquipe(val default: String) // "teamName": { "default": "..." }

data class Equipe(
    val teamName: NomEquipe, // pcque l'api a mis "NomEquipe" en forme d'objet au lieu de String
    val points: Int,
    val wins: Int,
    val losses: Int
)

data class Classement(val standings: List<Equipe>) // la liste des équipes

// le JSON que la LNH renvoie : { "standings": [ { "teamName": { "default": "Canadiens" }, "points": 40, "wins": 18, "losses": 10 }, ... ] }

// REQUÊTE
interface LnhService {
    @GET("standings/now") // https://api-web.nhle.com/v1/standings/now ( l'endroit à prendre les INFOS)
    suspend fun getClassement(): Classement // suspend: attend reponse de L'api
}

// RETROFIT
object LnhApi { // crée 1 instance de LnhApi pour toute la durée de l'application
    val service: LnhService = Retrofit.Builder()
        .baseUrl("https://api-web.nhle.com/v1/") // API publique de la LNH (pas de clé)
        .addConverterFactory(GsonConverterFactory.create()) // JSON converti avec Gson EN kotlin
        .build()
        .create(LnhService::class.java) // rend LnhService FONCTOINNEL
}
