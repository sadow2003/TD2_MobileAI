package fr.unica.miage.zougagh.pizzapp.data

import androidx.lifecycle.ViewModel
import fr.unica.miage.zougagh.pizzapp.model.Pizza
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CartViewModel {
    data class CartItem(
        val pizza: Pizza,
        val extraCheese: Int, //
        var quantity: Int = 1
    )
    data class CartUiState(
        val items: List<CartItem> = listOf(),
        val totalPrice: Double = 0.0
    )
    class CartViewModel : ViewModel() {

        private val _uiState = MutableStateFlow(CartUiState())
        val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

        fun addPizzaToCart(pizza: Pizza, extraCheese: Int) {
            val currentItems = _uiState.value.items.toMutableList()
            currentItems.add(CartItem(pizza = pizza, extraCheese = extraCheese))

            _uiState.value = _uiState.value.copy(items = currentItems)
            updateTotalPrice()
        }

        fun removePizza(item: CartItem) {
        }

        fun updateQuantity(item: CartItem, newQuantity: Int) {
        }

        private fun updateTotalPrice() {
            val total = _uiState.value.items.sumOf {
                it.pizza.price * it.quantity
            }
            _uiState.value = _uiState.value.copy(totalPrice = total)
        }
    }
}