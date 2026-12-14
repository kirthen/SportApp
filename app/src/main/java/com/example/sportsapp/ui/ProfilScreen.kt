package com.example.sportsapp.ui

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sportsapp.data.Profil
import com.example.sportsapp.data.Role
import java.io.ByteArrayOutputStream

// Écran 4 : profils (CRUD avec Room)
@Composable
fun ProfilScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfilViewModel = viewModel()
) {
    val profils by viewModel.profils.collectAsState(initial = emptyList()) // on ecoute la table ( emptylist EN attendant Room).

    // Formulaire
    var nom by remember { mutableStateOf("") } // ce qui est tapé dans "Nom"
    var photo by remember { mutableStateOf("") } // la photo (rien au defaut)
    var role by remember { mutableStateOf(Role.JOUEUR) } // Le rôle coché (JOUEUR par défaut)
    var profilChoisi by remember { mutableStateOf<Profil?>(null) } // null = nouveau profil

    // Vider le formulaire
    fun vider() {
        nom = ""
        photo = ""
        role = Role.JOUEUR
        profilChoisi = null
    }

    // Caméra
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap -> // Prépare l'ouverture de l'appareil photo
          // si photo revient      // transforme en texte
        if (bitmap != null) photo = bitmapEnTexte(bitmap)
    }

    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Formulaire
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Photo
                PhotoProfil(
                    photo = photo,
                    taille = 120.dp,
                    modifier = Modifier.clickable { camera.launch(null) }
                )
                Text("Touchez pour prendre une photo", style = MaterialTheme.typography.bodySmall)

                // Nom
                OutlinedTextField(
                    value = nom,
                    onValueChange = { nom = it },
                    label = { Text("Nom") },
                    modifier = Modifier.fillMaxWidth()
                )

                // Rôle
                Role.entries.forEach { r -> // for du enum class
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(selected = role == r, onClick = { role = r })
                        Text(r.name)
                    }
                }

                // Boutons
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        enabled = nom.isNotBlank() && photo.isNotEmpty(), // actif seulement avec NOM et PHOTO
                        onClick = {
                            viewModel.sauvegarder( // C ou U (POUR le boutton modifier, si id == id, modifie)
                                Profil(id = profilChoisi?.id ?: 0, nom = nom, photo = photo, role = role) // id du profil choisi, sinon 0 (= nouveau)
                            )
                            vider() // On vide le formulaire
                        }
                    ) {
                        Text(if (profilChoisi == null) "Ajouter" else "Modifier")
                    }
                    if (profilChoisi != null) { // si un profile est sélectionné
                        OutlinedButton(onClick = {
                            viewModel.supprimer(profilChoisi!!)
                            vider()
                        }) {
                            Text("Supprimer")
                        }
                        OutlinedButton(onClick = { vider() }) {
                            Text("Annuler")
                        }
                    }
                }
            }
        }

        // Liste (clic = modifier)
        items(profils, key = { it.id }) { p ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        profilChoisi = p
                        nom = p.nom
                        photo = p.photo
                        role = p.role
                    }
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PhotoProfil(photo = p.photo, taille = 56.dp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(p.nom, style = MaterialTheme.typography.titleMedium)
                        Text(p.role.name, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

// Photo ronde (📷 si vide)
@Composable
fun PhotoProfil(photo: String, taille: Dp, modifier: Modifier = Modifier) {
    val bitmap = texteEnBitmap(photo) // RECONVERTIT le texte en image pour afficher
    // si y'a un image
    if (bitmap != null) {
        Image(
            bitmap = bitmap.asImageBitmap(), // convertit en format de Compose POUR utiliser Image()
            contentDescription = "Photo",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(taille)
                .clip(CircleShape)
        )
    } else {
        Box(
            modifier = modifier
                .size(taille)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Text("📷")
        }
    }
}

// Photo -> texte (pour Room)
fun bitmapEnTexte(bitmap: Bitmap): String {
    val sortie = ByteArrayOutputStream() // recoit les octets
    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, sortie) // compress en JPEG (quality 90)
    return Base64.encodeToString(sortie.toByteArray(), Base64.NO_WRAP) // Octets → texte Base64
}

// Texte -> photo (pour l'afficher)
fun texteEnBitmap(texte: String): Bitmap? {
    if (texte.isEmpty()) return null // pas de texte = null
    val octets = Base64.decode(texte, Base64.NO_WRAP) // Texte → octets
    return BitmapFactory.decodeByteArray(octets, 0, octets.size) // Octets → image
}
