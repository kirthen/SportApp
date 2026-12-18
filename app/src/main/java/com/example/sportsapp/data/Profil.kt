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

// RÔLES
enum class Role { JOUEUR, ENTRAINEUR, ARBITRE }

// TABLE (Entity), defini table
@Entity(tableName = "profils")
data class Profil(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // id automatique
    val nom: String,
    val photo: String, // photo en texte (Base64)
    val role: Role
)

// CRUD (Dao), actions avec le data
@Dao
interface ProfilDao {
    @Insert
    suspend fun ajouter(profil: Profil) // C : Create

    @Query("SELECT * FROM profils")
    fun tousLesProfils(): Flow<List<Profil>> // R : Read

    @Update
    suspend fun modifier(profil: Profil) // U : Update

    @Delete
    suspend fun supprimer(profil: Profil) // D : Delete
}

// BASE DE DONNÉES, creer db
@Database(entities = [Profil::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profilDao(): ProfilDao

    companion object {
        private var instance: AppDatabase? = null

        // Une seule base pour toute l'app
        fun getDatabase(context: Context): AppDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(context, AppDatabase::class.java, "sports_db").build()
            }
            return instance!!
        }
    }
}
