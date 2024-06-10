package it.unisannio.ingsw24.foodscanner.restaurant.presentation;

import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogic;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogicImpl;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.SortByTime;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAOMongo;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class RestaurantClientDAOMongo {

    public static void main(String[] args) {

        // Prova stampa oggetti presi dal Db mongo in oggetti java stampati in output.

        RestaurantDAO Ristoranti= new RestaurantDAOMongo();

        ArrayList<Restaurant> listRistoranti = Ristoranti.getAllRestaurants();

        System.out.println(listRistoranti);

        RestaurantLogic logic = new RestaurantLogicImpl();
        // Prove per vedere filtro se funziona
        ArrayList<Restaurant> ristorantiBN=Ristoranti.searchRestaurantsByPosition("Benevento");
        System.out.println("Ristoranti di benevento");
        System.out.println(ristorantiBN);
        System.out.println("Ristoranti che vendono focaccia zucchine");
        ArrayList<Restaurant> ristorantiLasagna=logic.searchRestaurantByItem("Firenze","focaccia zucchine");
        System.out.println(ristorantiLasagna);
        // Prova per vedere se ordina per tempo

        System.out.println("Ristoranti non ordinati \n");
        SortByTime sortTime = new SortByTime();
        System.out.println("Ristoranti ordinati per tempo \n");
        Rating rating = new Rating(1,4.3234234,"gg",1);
        System.out.println(rating);
    }
}
