package it.unisannio.ingsw24.restaurant.presentation;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAOMongo;

import java.util.ArrayList;

public class RestaurantClientDAOMongo {

    public static void main(String[] args) {

        // Prova stampa oggetti presi dal Db mongo in oggetti java stampati in output.

        RestaurantDAOMongo Ristoranti = new RestaurantDAOMongo();

        ArrayList<Restaurant> listRistoranti = Ristoranti.getAllRestaurants();

        // Prove stampa Ristoranti nel Db
        System.out.println(listRistoranti.toString());

    }

}
