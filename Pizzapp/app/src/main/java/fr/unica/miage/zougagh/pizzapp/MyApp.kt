package fr.unica.miage.zougagh.pizzapp


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import fr.unica.ds4h.miage.pizzapp.data.DataSource

import fr.unica.miage.zougagh.pizzapp.Screens.*
import fr.unica.miage.zougagh.pizzapp.model.Pizza

@kotlinx.serialization.Serializable
object PizzaList // [cite: 77]

@kotlinx.serialization.Serializable
data class PizzaRoute(val idPizza: Int) // [cite: 78]

@Composable
fun MyApp() {
    var navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PizzaList
    ) {
        composable<PizzaList> {
            PizzaMenu(
                menu = DataSource().loadPizzas(),
                modifier = Modifier.fillMaxSize().padding(16.dp),
                navController = navController
            )
        }
        composable<PizzaRoute> { backStackEntry ->
            val pizzaRoute = backStackEntry.toRoute<PizzaRoute>()
            DetailPizza(pizza = DataSource().loadPizza(pizzaRoute.idPizza))
        }
    }
}

private fun DataSource.loadPizza(i: kotlin.Int): fr.unica.miage.zougagh.pizzapp.model.Pizza {}
