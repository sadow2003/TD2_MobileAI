package fr.unica.miage.zougagh.pizzapp.Screens

// Add all necessary imports:
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import fr.unica.miage.zougagh.pizzapp.data.CartViewModel
import fr.unica.miage.zougagh.pizzapp.data.CartViewModel.CartItem
import fr.unica.miage.zougagh.pizzapp.model.Pizza
import org.w3c.dom.Text


@Composable
fun DetailPizza(pizza: Pizza, modifier: Modifier = Modifier,cartViewModel: CartViewModel,) {
    var extraCheese by remember { mutableStateOf(50) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                cartViewModel.addPizzaToCart(pizza, extraCheese)
            }) {
                Icon(Icons.Filled.ShoppingCart, contentDescription = "Order")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = pizza.image),
                contentDescription = pizza.name,
                contentScale = androidx.compose.ui.layout.ContentScale.FillBounds,
                modifier = Modifier
                    .size(400.dp)
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = pizza.name, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Price: $${pizza.price}")
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Extra Cheese: $extraCheese")
            Slider(
                value = extraCheese.toFloat(),
                onValueChange = { extraCheese = it.toInt() },
                valueRange = 0f..100f,
                steps = 4
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun CartViewModel.addPizzaToCart(
    pizza: Pizza,
    i: Int
) {
}
