package com.example.sportsapp.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// crée la base de donnée avec Dao

// RÔLES
enum class Role { JOUEUR, ENTRAINEUR, ARBITRE } // données fixes

// TABLE (Entity)
@Entity(tableName = "profils")
data class Profil(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // id automatique
    val nom: String,
    val photo: String, // photo en texte (Base64)
    val role: Role
)

// CRUD (Dao)
@Dao                  // liste des actions sur la table sql
interface ProfilDao {
    @Insert
    suspend fun ajouter(profil: Profil) // C : Create

    @Query("SELECT * FROM profils")
    fun tousLesProfils(): Flow<List<Profil>> // R : Read  (flow pour update constantly dependant de la table sql)

    @Update
    suspend fun modifier(profil: Profil) // U : Update

    @Delete
    suspend fun supprimer(profil: Profil) // D : Delete
}

// BASE DE DONNÉES
@Database(entities = [Profil::class], version = 1, exportSchema = false) // utiliser "Profil" pour definir table de la base de données
abstract class AppDatabase : RoomDatabase() { // abtrasct = Room complète le reste du code
    abstract fun profilDao(): ProfilDao // pour utiliser l'interface Dao en haut

    companion object { // permet d'utiliser une fonction directement depuis la classe
        private var instance: AppDatabase? = null // La base unique (vide au début)

        // Une seule base pour toute l'app
        fun getDatabase(context: Context): AppDatabase {
            if (instance == null) { // si instace de base de donnée existe pas encore
                // on le CRÉE
                instance = Room.databaseBuilder(context, AppDatabase::class.java, "sports_db").build()
            }
            return instance!! // doit pas etre nulle sinon l'application plante
        }
    }
}
