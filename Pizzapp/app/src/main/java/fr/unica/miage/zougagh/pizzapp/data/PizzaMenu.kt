package fr.unica.miage.zougagh.pizzapp.data

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import fr.unica.miage.zougagh.pizzapp.PizzaCard
import fr.unica.miage.zougagh.pizzapp.PizzaRoute

@Composable
    fun PizzaMenu(
        viewModel: PizzaViewModel, //
        navController: NavController
    ) {
        // Collecte l'état du ViewModel
        val uiState by  viewModel.uiState.collectAsState() //

        LazyColumn {
            items(uiState.pizzas) { pizza ->
                PizzaCard(
                    pizza = pizza,
                    modifier = Modifier.padding(16.dp),
                    onClickPizza = {
                        val pizzaId = uiState.pizzas.indexOf(pizza)
                        navController.navigate(PizzaRoute(idPizza = pizzaId))
                    }
                )
            }
        }
    }
