package fr.unica.ds4h.miage.pizzapp.data


import fr.unica.miage.zougagh.pizzapp.R
import fr.unica.miage.zougagh.pizzapp.model.Pizza

class DataSource() {
    fun loadPizza(id: Int): Pizza{
        return loadPizzas()[id]
    }
}