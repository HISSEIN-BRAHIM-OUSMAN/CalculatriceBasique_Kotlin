// Déclaration du package de l'application
package com.example.calculatricebasique

// Import de mutableStateOf pour créer des états mutables dans Compose
import androidx.compose.runtime.mutableStateOf
// Import de ViewModel, classe de base pour gérer les données UI
import androidx.lifecycle.ViewModel
// Import de l'énumération des opérateurs de calcul
import com.example.calculatricebasique.CalculationOperator
// Import de la classe sealed pour les événements UI
import com.example.calculatricebasique.UiEvent
// Import de la data class représentant l'état de l'interface
import com.example.calculatricebasique.UiState
// Import de MutableStateFlow pour créer un flux d'état mutable
import kotlinx.coroutines.flow.MutableStateFlow
// Import de asStateFlow pour exposer le flux en lecture seule
import kotlinx.coroutines.flow.asStateFlow
// Import de update pour mettre à jour le StateFlow de manière sécurisée
import kotlinx.coroutines.flow.update

// Déclaration de la classe ViewModel qui hérite de ViewModel
class CalculatorViewModel : ViewModel() {

    // Création d'un StateFlow privé et mutable contenant l'état UI initial
    private val _uiState = MutableStateFlow(UiState())
    // Exposition publique du StateFlow en lecture seule pour les composables
    val uiState = _uiState.asStateFlow()

    // Fonction publique qui reçoit et traite tous les événements UI
    fun onUiEvent(event: UiEvent) {
        // Expression when pour distribuer les événements selon leur type
        when (event) {
            // Si l'événement est un clic sur 0, appeler appendNumber avec le caractère
            is UiEvent.On0Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 1, appeler appendNumber avec le caractère
            is UiEvent.On1Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 2, appeler appendNumber avec le caractère
            is UiEvent.On2Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 3, appeler appendNumber avec le caractère
            is UiEvent.On3Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 4, appeler appendNumber avec le caractère
            is UiEvent.On4Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 5, appeler appendNumber avec le caractère
            is UiEvent.On5Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 6, appeler appendNumber avec le caractère
            is UiEvent.On6Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 7, appeler appendNumber avec le caractère
            is UiEvent.On7Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 8, appeler appendNumber avec le caractère
            is UiEvent.On8Clicked -> appendNumber(event.character!!)
            // Si l'événement est un clic sur 9, appeler appendNumber avec le caractère
            is UiEvent.On9Clicked -> appendNumber(event.character!!)

            // Si l'événement est un clic sur la virgule décimale, appeler appendDecimal
            is UiEvent.OnDecimalClicked -> appendDecimal()

            // Si l'événement est un clic sur +, définir l'opérateur ADDITION
            is UiEvent.onPlusClicked -> setOperator(CalculationOperator.ADDITION)
            // Si l'événement est un clic sur -, définir l'opérateur SUBSTRACTION
            is UiEvent.onMinusClicked -> setOperator(CalculationOperator.SUBSTRACTION)
            // Si l'événement est un clic sur ×, définir l'opérateur MULTIPLICATION
            is UiEvent.onTimesClicked -> setOperator(CalculationOperator.MULTIPLICATION)
            // Si l'événement est un clic sur ÷, définir l'opérateur DIVISION
            is UiEvent.onDivisionClicked -> setOperator(CalculationOperator.DIVISION)

            // Si l'événement est un clic sur %, définir l'opérateur MODULO
            is UiEvent.onModuloClicked -> setOperator(CalculationOperator.MODULO)

            // Si l'événement est un clic sur C (clear), supprimer le dernier caractère
            is UiEvent.onClear -> clearLastCharacter()
            // Si l'événement est un clic sur AC (all clear), tout réinitialiser
            is UiEvent.onClearAll -> clearAll()
            // Si l'événement est un clic sur =, calculer le résultat
            is UiEvent.onEgalClicked -> calculateResult()
        }
    }

    // Fonction publique pour ajouter un chiffre au nombre en cours de saisie
    fun appendNumber(number: String) {
        // Vérifier si aucun opérateur n'a été sélectionné (saisie du premier nombre)
        if (uiState.value.currentOperator == CalculationOperator.NONE) {
            // Commentaire : Saisie du premier nombre
            // Calculer le nouveau premier nombre selon la logique suivante
            val newFirstNumber = if (uiState.value.firstNumber == "0") {
                // Si le premier nombre actuel est "0"
                // Si le nouveau chiffre est aussi "0", garder "0", sinon remplacer par le nouveau chiffre
                if (number == "0") "0" else number
            } else {
                // Sinon, concaténer le nouveau chiffre au premier nombre existant
                uiState.value.firstNumber + number
            }

            // Mettre à jour l'état UI avec le nouveau premier nombre
            _uiState.update {
                // Créer une copie de l'état avec les nouvelles valeurs
                it.copy(
                    // Mettre à jour le premier nombre
                    firstNumber = newFirstNumber,
                    // Mettre à jour l'expression de calcul affichée
                    calculationExpression = newFirstNumber
                )
            }
        } else {
            // Commentaire : Saisie du second nombre
            // Concaténer le nouveau chiffre au second nombre existant
            val newSecondNumber = uiState.value.secondNumber + number

            // Mettre à jour l'état UI avec le nouveau second nombre
            _uiState.update {
                // Créer une copie de l'état avec les nouvelles valeurs
                it.copy(
                    // Mettre à jour le second nombre
                    secondNumber = newSecondNumber,
                    // Mettre à jour l'expression complète : "nombre1 opérateur nombre2"
                    calculationExpression = "${uiState.value.firstNumber} ${uiState.value.currentOperator.symbol} $newSecondNumber"
                )
            }
        }
    }

    // Fonction privée pour ajouter une virgule décimale au nombre en cours
    private fun appendDecimal() {
        // Déterminer quel nombre est actuellement en cours de saisie
        val currentNumber = if (uiState.value.currentOperator == CalculationOperator.NONE) {
            // Si aucun opérateur, c'est le premier nombre
            uiState.value.firstNumber
        } else {
            // Sinon, c'est le second nombre
            uiState.value.secondNumber
        }

        // Vérifier que le nombre ne contient pas déjà une virgule
        if (!currentNumber.contains(".")) {
            // Calculer le nouveau nombre avec la virgule
            val newNumber = if (currentNumber.isEmpty() || currentNumber == "0") {
                // Si le nombre est vide ou "0", commencer par "0."
                "0."
            } else {
                // Sinon, ajouter "." à la fin du nombre existant
                "$currentNumber."
            }

            // Vérifier si on modifie le premier ou le second nombre
            if (uiState.value.currentOperator == CalculationOperator.NONE) {
                // Mettre à jour le premier nombre avec la virgule
                _uiState.update {
                    // Créer une copie de l'état
                    it.copy(
                        // Mettre à jour le premier nombre
                        firstNumber = newNumber,
                        // Mettre à jour l'expression affichée
                        calculationExpression = newNumber
                    )
                }
            } else {
                // Mettre à jour le second nombre avec la virgule
                _uiState.update {
                    // Créer une copie de l'état
                    it.copy(
                        // Mettre à jour le second nombre
                        secondNumber = newNumber,
                        // Mettre à jour l'expression complète affichée
                        calculationExpression = "${uiState.value.firstNumber} ${uiState.value.currentOperator.symbol} $newNumber"
                    )
                }
            }
        }
    }

    // Fonction privée pour définir l'opérateur arithmétique
    private fun setOperator(operator: CalculationOperator) {
        // Vérifier qu'un premier nombre a été saisi avant de définir l'opérateur
        if (uiState.value.firstNumber.isNotEmpty()) {
            // Mettre à jour l'état avec le nouvel opérateur
            _uiState.update {
                // Créer une copie de l'état
                it.copy(
                    // Définir l'opérateur actuel
                    currentOperator = operator,
                    // Mettre à jour l'expression affichée : "nombre1 opérateur"
                    calculationExpression = "${it.firstNumber} ${operator.symbol}"
                )
            }
        }
    }

    // Fonction privée pour supprimer le dernier caractère saisi
    private fun clearLastCharacter() {
        // Vérifier si un résultat est affiché
        if (uiState.value.answer.isNotEmpty()) {
            // Si oui, tout effacer
            clearAll()
            // Sortir de la fonction
            return
        }

        // Mettre à jour l'état en fonction de ce qui doit être supprimé
        _uiState.update { currentState ->
            // Expression when pour déterminer quoi supprimer
            when {
                // Si le second nombre n'est pas vide, supprimer son dernier caractère
                currentState.secondNumber.isNotEmpty() -> {
                    // Supprimer le dernier caractère du second nombre
                    val newSecondNumber = currentState.secondNumber.dropLast(1)
                    // Créer une copie de l'état avec le second nombre modifié
                    currentState.copy(
                        // Mettre à jour le second nombre
                        secondNumber = newSecondNumber,
                        // Mettre à jour l'expression affichée
                        calculationExpression = "${currentState.firstNumber} ${currentState.currentOperator.symbol} $newSecondNumber"
                    )
                }
                // Si un opérateur est défini, le supprimer
                currentState.currentOperator != CalculationOperator.NONE -> {
                    // Créer une copie de l'état sans opérateur
                    currentState.copy(
                        // Réinitialiser l'opérateur à NONE
                        currentOperator = CalculationOperator.NONE,
                        // Afficher seulement le premier nombre
                        calculationExpression = currentState.firstNumber
                    )
                }
                // Si le premier nombre n'est pas vide, supprimer son dernier caractère
                currentState.firstNumber.isNotEmpty() -> {
                    // Supprimer le dernier caractère du premier nombre
                    val newFirstNumber = currentState.firstNumber.dropLast(1)
                    // Créer une copie de l'état avec le premier nombre modifié
                    currentState.copy(
                        // Mettre à jour le premier nombre
                        firstNumber = newFirstNumber,
                        // Mettre à jour l'expression affichée
                        calculationExpression = newFirstNumber
                    )
                }
                // Sinon, rien à effacer, retourner l'état actuel inchangé
                else -> currentState
            }
        }
    }

    // Fonction privée pour réinitialiser complètement la calculatrice
    private fun clearAll() {
        // Mettre à jour l'état avec les valeurs par défaut
        _uiState.update {
            // Créer une copie de l'état avec toutes les valeurs réinitialisées
            it.copy(
                // Réinitialiser le premier nombre à "0"
                firstNumber = "0",
                // Vider le second nombre
                secondNumber = "",
                // Réinitialiser l'opérateur à NONE
                currentOperator = CalculationOperator.NONE,
                // Réinitialiser l'expression affichée à "0"
                calculationExpression = "0",
                // Vider la réponse
                answer = ""
            )
        }
    }

    // Fonction privée pour calculer le résultat de l'opération
    private fun calculateResult() {
        // Vérifier que tous les éléments nécessaires au calcul sont présents
        if (uiState.value.firstNumber.isNotEmpty() &&
            uiState.value.secondNumber.isNotEmpty() &&
            uiState.value.currentOperator != CalculationOperator.NONE
        ) {
            // Convertir le premier nombre en Double (0.0 si échec)
            val num1 = uiState.value.firstNumber.toDoubleOrNull() ?: 0.0
            // Convertir le second nombre en Double (0.0 si échec)
            val num2 = uiState.value.secondNumber.toDoubleOrNull() ?: 0.0

            // Calculer le résultat selon l'opérateur sélectionné
            val result = when (uiState.value.currentOperator) {
                // Si addition, additionner les deux nombres
                CalculationOperator.ADDITION -> num1 + num2
                // Si soustraction, soustraire num2 de num1
                CalculationOperator.SUBSTRACTION -> num1 - num2
                // Si multiplication, multiplier les deux nombres
                CalculationOperator.MULTIPLICATION -> num1 * num2
                // Si division, diviser num1 par num2
                CalculationOperator.DIVISION -> {
                    // Vérifier que num2 n'est pas zéro pour éviter la division par zéro
                    if (num2 != 0.0) num1 / num2 else Double.NaN
                }
                // Si modulo, calculer le reste de la division
                CalculationOperator.MODULO -> num1 % num2
                // Pour tout autre cas (ne devrait pas arriver), retourner 0.0
                else -> 0.0
            }

            // Formater le résultat différemment selon l'opérateur
            val formattedResult = when (uiState.value.currentOperator) {
                // Pour division et modulo, conserver les décimales
                CalculationOperator.DIVISION, CalculationOperator.MODULO -> {
                    // Commentaire : Garde les décimales pour division et modulo
                    // Si le résultat est NaN (division par zéro), afficher "Erreur"
                    if (result.isNaN()) "Erreur" else result.toString()
                }
                // Pour les autres opérations, arrondir à l'entier
                else -> {
                    // Commentaire : Arrondit à l'entier pour les autres opérations
                    // Convertir en Long puis en String pour supprimer les décimales
                    result.toLong().toString()
                }
            }

            // Mettre à jour l'état avec le résultat calculé
            _uiState.update {
                // Créer une copie de l'état avec les nouvelles valeurs
                it.copy(
                    // Le résultat devient le nouveau premier nombre (pour enchaîner les calculs)
                    firstNumber = formattedResult,
                    // Vider le second nombre
                    secondNumber = "",
                    // Réinitialiser l'opérateur à NONE
                    currentOperator = CalculationOperator.NONE,
                    // Afficher l'expression complète avec le signe égal
                    calculationExpression = "${uiState.value.firstNumber} ${uiState.value.currentOperator.symbol} ${uiState.value.secondNumber} =",
                    // Stocker le résultat dans answer
                    answer = formattedResult
                )
            }
        }
    }

    // Fonction publique pour gérer la sélection d'un nouvel opérateur
    fun onOperatorSelected(operator: CalculationOperator) {
        // Commentaire : Si on a déjà un résultat et qu'on appuie sur un nouvel opérateur
        // Vérifier si une opération complète est en cours
        if (uiState.value.secondNumber.isNotEmpty() &&
            uiState.value.currentOperator != CalculationOperator.NONE) {
            // Commentaire : Calculer d'abord le résultat actuel
            // Calculer le résultat de l'opération en cours avant d'appliquer le nouvel opérateur
            calculateResult()
        }

        // Mettre à jour l'état avec le nouvel opérateur
        _uiState.update {
            // Créer une copie de l'état
            it.copy(
                // Définir le nouvel opérateur
                currentOperator = operator,
                // Mettre à jour l'expression affichée avec le nouvel opérateur
                calculationExpression = "${uiState.value.firstNumber} ${operator.symbol}"
            )
        }
    }

}