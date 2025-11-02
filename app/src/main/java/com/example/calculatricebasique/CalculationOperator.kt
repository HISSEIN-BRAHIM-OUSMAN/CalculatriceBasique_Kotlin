// Déclaration du package de l'application
package com.example.calculatricebasique

// Déclaration d'une classe enum (énumération) nommée CalculationOperator
// Cette classe représente un ensemble fixe et limité d'opérateurs de calcul possibles
// Le constructeur principal accepte un paramètre optionnel 'symbol' de type String avec valeur par défaut null
enum class CalculationOperator(val symbol: String? = null) {

    // Constante enum représentant l'absence d'opérateur
    // Aucun symbole n'est associé (utilise la valeur par défaut null)
    NONE,

    // Constante enum représentant l'opération d'addition
    // Associée au symbole "+" passé au constructeur
    ADDITION("+"),

    // Constante enum représentant l'opération de soustraction
    // Associée au symbole "-" passé au constructeur
    SUBSTRACTION("-"),

    // Constante enum représentant l'opération de multiplication
    // Associée au symbole "*" passé au constructeur
    MULTIPLICATION("*"),

    // Constante enum représentant l'opération de division
    // Associée au symbole "/" passé au constructeur
    DIVISION("/"),

    // Constante enum représentant l'opération modulo (reste de la division)
    // Associée au symbole "%" passé au constructeur
    MODULO("%") // Ajout du nouvel opérateur pour le modulo
}
