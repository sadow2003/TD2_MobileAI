package fr.unica.miage.zougagh.pizzapp.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.unica.miage.zougagh.pizzapp.data.CartViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.items

@Composable
fun CartScreen(cartViewModel: CartViewModel) {
    val uiState by cartViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Mon Caddy", style = MaterialTheme.typography.headlineLarge)

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(uiState.items) { item ->
                Text("${item.pizza.name} (Fromage: ${item.extraCheese}) x ${item.quantity}")
                // (Ajoutez des boutons pour modifier/supprimer)
            }
        }

        Text(
            "Total : ${uiState.totalPrice} €", //
            style = MaterialTheme.typography.headlineMedium
        )
    }
}