package it.unisannio.ingsw24.restaurant.presentation;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.restaurant.logic.RestaurantLogic;
import it.unisannio.ingsw24.restaurant.logic.RestaurantLogicImpl;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAOMongo;

import java.util.ArrayList;

public class RestaurantClientDAOMongo {

    public static void main(String[] args) {

        // Prova stampa oggetti presi dal Db mongo in oggetti java stampati in output.

        RestaurantDAO Ristoranti= new RestaurantDAOMongo();

        ArrayList<Restaurant> listRistoranti = Ristoranti.getAllRestaurants();

        System.out.println(listRistoranti);

        // Prove stampa Ristoranti nel Db ma noffunziona
        RestaurantLogic RistorantiLogic = new RestaurantLogicImpl(Ristoranti);
        RistorantiLogic.searchRestaurantByPosition("Benevento");

        System.out.println(RistorantiLogic.searchRestaurantByPosition("Benevento"));

    }

}
