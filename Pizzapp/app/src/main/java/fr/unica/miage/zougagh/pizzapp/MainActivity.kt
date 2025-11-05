package fr.unica.miage.zougagh.pizzapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.unica.miage.zougagh.pizzapp.model.Pizza
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import fr.unica.miage.zougagh.pizzapp.MyApp
import fr.unica.miage.zougagh.pizzapp.ui.theme.PizzappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzappTheme {
                MyApp()
            }
        }
    }
}
@Composable
fun PizzaCard(
    pizza: Pizza,
    modifier: Modifier = Modifier,
    onClickPizza: () -> Unit  // [cite: 85]
) {
    Card(
        modifier = modifier,
        onClick = onClickPizza // [cite: 86]
    ) {
        Column(modifier = modifier) {
            Image(
                painter = painterResource(id = pizza.image),
                contentDescription = pizza.name,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Text(
                text = pizza.name,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Prix = " + pizza.price.toString() + "€",
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

@Composable
fun PizzaMenu(
    menu: List<Pizza>,
    modifier: Modifier = Modifier,
    navController: NavController
) {
    LazyColumn(modifier = modifier) {
        items(menu) { pizza ->
            PizzaCard(
                pizza = pizza,
                modifier = Modifier.padding(16.dp),
                onClickPizza = { // [cite: 89]
                    navController.navigate(route = PizzaRoute(menu.indexOf(pizza)))
                }
            )
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
            .background(color = Color.Yellow),
        style = MaterialTheme.typography.headlineSmall
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PizzaCard(
        pizza = Pizza(name = "Capricciosa", price = 12.5, R.drawable.pizza1),
        modifier = TODO(),
        onClickPizza = TODO()
    ) // Use a valid drawable name
}