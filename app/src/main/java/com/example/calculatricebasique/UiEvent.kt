// Déclaration du package de l'application
package com.example.calculatricebasique

// Déclaration d'une classe sealed (scellée) qui représente tous les événements UI possibles
// Les paramètres optionnels 'character' et 'operator' sont définis avec des valeurs par défaut null
sealed class UiEvent(val character: String? = null, val operator: CalculationOperator? = null) {

    // Commentaire de section : Événements numériques

    // Objet singleton représentant le clic sur le bouton "0"
    // Hérite de UiEvent et passe "0" comme caractère
    data object On0Clicked : UiEvent(character = "0")

    // Objet singleton représentant le clic sur le bouton "1"
    // Hérite de UiEvent et passe "1" comme caractère
    data object On1Clicked : UiEvent(character = "1")

    // Objet singleton représentant le clic sur le bouton "2"
    // Hérite de UiEvent et passe "2" comme caractère
    data object On2Clicked : UiEvent(character = "2")

    // Objet singleton représentant le clic sur le bouton "3"
    // Hérite de UiEvent et passe "3" comme caractère
    data object On3Clicked : UiEvent(character = "3")

    // Objet singleton représentant le clic sur le bouton "4"
    // Hérite de UiEvent et passe "4" comme caractère
    data object On4Clicked : UiEvent(character = "4")

    // Objet singleton représentant le clic sur le bouton "5"
    // Hérite de UiEvent et passe "5" comme caractère
    data object On5Clicked : UiEvent(character = "5")

    // Objet singleton représentant le clic sur le bouton "6"
    // Hérite de UiEvent et passe "6" comme caractère
    data object On6Clicked : UiEvent(character = "6")

    // Objet singleton représentant le clic sur le bouton "7"
    // Hérite de UiEvent et passe "7" comme caractère
    data object On7Clicked : UiEvent(character = "7")

    // Objet singleton représentant le clic sur le bouton "8"
    // Hérite de UiEvent et passe "8" comme caractère
    data object On8Clicked : UiEvent(character = "8")

    // Objet singleton représentant le clic sur le bouton "9"
    // Hérite de UiEvent et passe "9" comme caractère
    data object On9Clicked : UiEvent(character = "9")
    // Objet singleton représentant le clic sur le bouton de la virgule décimale
    // Hérite de UiEvent et passe "." comme caractère
    data object OnDecimalClicked : UiEvent(character = ".")

    // Objet singleton représentant le clic sur le bouton d'addition "+"
    // Hérite de UiEvent et passe l'opérateur ADDITION
    data object onPlusClicked : UiEvent(operator = CalculationOperator.ADDITION)

    // Objet singleton représentant le clic sur le bouton de soustraction "-"
    // Hérite de UiEvent et passe l'opérateur SUBSTRACTION
    data object onMinusClicked : UiEvent(operator = CalculationOperator.SUBSTRACTION)

    // Objet singleton représentant le clic sur le bouton de multiplication "×"
    // Hérite de UiEvent et passe l'opérateur MULTIPLICATION
    data object onTimesClicked : UiEvent(operator = CalculationOperator.MULTIPLICATION)

    // Objet singleton représentant le clic sur le bouton de division "÷"
    // Hérite de UiEvent et passe l'opérateur DIVISION
    data object onDivisionClicked : UiEvent(operator = CalculationOperator.DIVISION)

    // Objet singleton représentant le clic sur le bouton modulo "%"
    // Hérite de UiEvent et passe l'opérateur MODULO
    data object onModuloClicked : UiEvent(operator = CalculationOperator.MODULO)

    // Objet singleton représentant le clic sur le bouton "C" (Clear)
    // Hérite de UiEvent sans paramètres supplémentaires (utilise les valeurs par défaut null)
    data object onClear : UiEvent()

    // Objet singleton représentant le clic sur le bouton "AC" (All Clear)
    // Hérite de UiEvent sans paramètres supplémentaires (utilise les valeurs par défaut null)
    data object onClearAll : UiEvent()

    // Objet singleton représentant le clic sur le bouton "=" (Égal)
    // Hérite de UiEvent sans paramètres supplémentaires (utilise les valeurs par défaut null)
    data object onEgalClicked : UiEvent()
}
