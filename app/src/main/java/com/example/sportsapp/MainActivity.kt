package com.example.sportsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.sportsapp.ui.SportsApp // l'app (sportsapp.kt)
import com.example.sportsapp.ui.theme.SportsAppTheme // theme.kt

class MainActivity : ComponentActivity() { // mainactivity EST un écran android (herite de componentactivity)

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) { // onCreate RUN quand l'application run
        super.onCreate(savedInstanceState)
        setContent { // construit TOUTE le compose UI (theme + SportsApp) pour que les users peut voire l'app
            SportsAppTheme {
                val windowSize = calculateWindowSizeClass(this) // tablette ou telephone
                SportsApp(windowSize = windowSize.widthSizeClass) // lance l'app avec cette largeur
            }
        }
    }
}