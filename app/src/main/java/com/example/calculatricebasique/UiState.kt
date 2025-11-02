// Déclaration du package de l'application
package com.example.calculatricebasique

// Déclaration d'une data class nommée UiState pour représenter l'état de l'interface utilisateur
// Les data classes génèrent automatiquement equals(), hashCode(), toString(), copy() et componentN()
data class UiState(
    // Propriété représentant le premier nombre saisi par l'utilisateur
    // Type String avec valeur par défaut "0" pour afficher zéro au démarrage
    val firstNumber: String = "0", // Initialiser à "0"

    // Propriété représentant le second nombre saisi par l'utilisateur
    // Type String avec valeur par défaut vide (chaîne vide)
    val secondNumber: String = "",

    // Propriété représentant l'opérateur arithmétique actuellement sélectionné
    // Type CalculationOperator avec valeur par défaut NONE (aucun opérateur)
    val currentOperator: CalculationOperator = CalculationOperator.NONE,

    // Propriété représentant l'expression de calcul complète affichée à l'écran
    // Type String avec valeur par défaut "0" pour afficher zéro au démarrage
    val calculationExpression: String = "0", // Initialiser à "0"

    // Propriété représentant le résultat final du calcul
    // Type String avec valeur par défaut vide (pas de résultat au démarrage)
    val answer: String = ""
)
