package fr.unica.miage.zougagh.pizzapp


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import fr.unica.ds4h.miage.pizzapp.data.DataSource

import fr.unica.miage.zougagh.pizzapp.Screens.*
import fr.unica.miage.zougagh.pizzapp.data.CartViewModel
import fr.unica.miage.zougagh.pizzapp.data.PizzaViewModel
import fr.unica.miage.zougagh.pizzapp.model.Pizza
import kotlinx.serialization.Serializable


@Serializable
object Welcome // Nouvelle route

@Serializable
object Cart // Nouvelle route

@Serializable
object PizzaList

@Serializable
data class PizzaRoute(val idPizza: Int)

@Composable
fun MyApp() {
    val navController = rememberNavController()
    // Instancier les ViewModels ici pour les partager
    val pizzaViewModel: PizzaViewModel = viewModel()
    val cartViewModel: CartViewModel = viewModel()

    Scaffold(
        topBar = { MonTopBar() },
        bottomBar = { MaBottomBar(navController = navController) }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Welcome, // Commencer par l'écran d'accueil
            modifier = Modifier.padding(innerPadding) // Important : appliquer le padding
        ) {
            composable<Welcome> {
                WelcomeScreen(
                    onMenuClick = { navController.navigate(PizzaList) }
                )
            }
            composable<Cart> {
                CartScreen(
                    cartViewModel = TODO()
                ) //
            }
            composable<PizzaList> {
                PizzaMenu(
                    menu = DataSource().loadPizzas(), // Sera bientôt un ViewModel
                    navController = navController
                )
            }
            composable<PizzaRoute> { backStackEntry ->
                val pizzaRoute = backStackEntry.toRoute<PizzaRoute>()
                DetailPizza(
                    pizza = DataSource().loadPizza(pizzaRoute.idPizza),
                    modifier = TODO(),
                    cartViewModel = TODO()
                )
            }
            composable<PizzaList> {
                val pizzaViewModel: PizzaViewModel = viewModel()
                PizzaMenu(
                    viewModel=pizzaViewModel,
                    navController = navController,
                )
            }
            composable<PizzaRoute> { backStackEntry ->
                val pizzaViewModel: PizzaViewModel = viewModel() //
                val pizzaRoute = backStackEntry.toRoute<PizzaRoute>()
                DetailPizza(
                    pizza = pizzaViewModel.getPizzaById(pizzaRoute.idPizza),
                    modifier = TODO(),
                    cartViewModel = TODO()
                ) //
            }
            composable<PizzaRoute> { backStackEntry ->
                val pizzaRoute = backStackEntry.toRoute<PizzaRoute>()
                DetailPizza(
                    pizza = pizzaViewModel.getPizzaById(pizzaRoute.idPizza),
                    cartViewModel = cartViewModel // Passer le CartViewModel
                )
            }
            composable<Cart> {
                CartScreen(cartViewModel = cartViewModel) //
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MonTopBar(modifier: Modifier = Modifier) {
    TopAppBar(
        title = { Text("PizzApp") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}

object PizzaMenu {
    @Composable
    fun PizzaMenu(
        viewModel: PizzaViewModel, //
        navController: NavController
    ) {
        // Collecte l'état du ViewModel
        val uiState by viewModel.uiState.collectAsState() //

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

}

@Composable
fun MaBottomBar(navController: NavController, modifier: Modifier = Modifier) {
    NavigationBar {
        // Icône pour le Menu
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Menu contentDescription = "Menu") },
            label = { Text("Menu") },
            selected = false, // (Gérez l'état de sélection si vous le souhaitez)
            onClick = { navController.navigate(PizzaList) }
        )
        // Icône pour le Caddy
        NavigationBarItem(
            icon = { Icon(Icons.Filled.ShoppingCart, contentDescription = "Caddy") },
            label = { Text("Caddy") },
            selected = false,
            onClick = { navController.navigate(Cart) }
        )
    }
}

