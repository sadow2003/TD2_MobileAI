package fr.unica.miage.zougagh.pizzapp.data

import androidx.lifecycle.ViewModel
import fr.unica.ds4h.miage.pizzapp.data.DataSource
import fr.unica.miage.zougagh.pizzapp.model.Pizza
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PizzaViewModel : ViewModel() {

    // _uiState est privé et modifiable
    private val _uiState = MutableStateFlow(PizzaUiState())
    // uiState est public et en lecture seule
    val uiState: StateFlow<PizzaUiState> = _uiState.asStateFlow()

    init {
        // Charger les pizzas dès la création du ViewModel
        loadPizzas()
    }

    private fun loadPizzas() {
        _uiState.value = PizzaUiState(pizzas = DataSource().loadPizzas())
    }

    fun getPizzaById(id: Int): Pizza {
        // (Vous pouvez améliorer la gestion d'erreur ici)
        return _uiState.value.pizzas[id]
    }
}

// Un état pour contenir la liste
data class PizzaUiState(
    val pizzas: List<Pizza> = listOf()
)