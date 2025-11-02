package com.example.calculatricebasique // Déclare le package de l'application.

import android.os.Bundle // Importe la classe Bundle pour gérer les données de l'activité.
import androidx.activity.ComponentActivity // Importe la classe de base pour les activités utilisant Jetpack Compose.
import androidx.activity.compose.setContent // Importe la fonction pour définir le contenu de l'activité avec Compose.
import androidx.activity.enableEdgeToEdge // Importe la fonction pour activer le mode plein écran.
import androidx.compose.foundation.layout.fillMaxSize // Importe le modificateur pour remplir la taille maximale de l'écran.
import androidx.compose.foundation.layout.padding // Importe le modificateur pour ajouter des marges internes.
import androidx.compose.material3.Scaffold // Importe la classe Scaffold pour structurer l'interface utilisateur.
import androidx.compose.material3.Text // Importe le composant Text pour afficher du texte.
import androidx.compose.runtime.Composable // Importe l'annotation Composable pour définir des fonctions composables.
import androidx.compose.ui.Modifier // Importe la classe Modifier pour modifier les éléments de l'interface utilisateur.
import androidx.compose.ui.tooling.preview.Preview // Importe l'annotation Preview pour prévisualiser les composables.
import com.example.calculatricebasique.ui.theme.CalculatriceBasiqueTheme // Importe le thème de l'application.
import android.content.res.Configuration // Importe la classe Configuration pour gérer les configurations de l'appareil.
//import com.example.calculator.presentation.CalculatorScreen
import com.example.calculatricebasique.presentation.CalculatorScreen

class MainActivity : ComponentActivity() { // Déclare la classe MainActivity qui hérite de ComponentActivity.
    override fun onCreate(savedInstanceState: Bundle?) { // Redéfinit la méthode onCreate pour initialiser l'activité.
        super.onCreate(savedInstanceState) // Appelle la méthode onCreate de la classe parente pour effectuer les initialisations de base.
        enableEdgeToEdge() // Active le mode plein écran pour que le contenu s'étende jusqu'aux bords de l'écran.
        setContent { // Définit le contenu de l'activité avec un bloc composable.
            CalculatriceBasiqueTheme { // Applique le thème de l'application.
                CalculatorScreen() // Appelle la fonction CalculatorScreen pour afficher l'interface de la calculatrice.
            }
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO) // Annotation pour prévisualiser le composable en mode nuit.
@Composable // Indique que la fonction est un composable.
fun DefaultPreview() { // Déclare la fonction DefaultPreview pour afficher un aperçu de l'interface.
    CalculatriceBasiqueTheme { // Applique le thème de l'application pour l'aperçu.
        CalculatorScreen() // Appelle la fonction CalculatorScreen pour afficher l'interface de la calculatrice dans l'aperçu.
    }
}
