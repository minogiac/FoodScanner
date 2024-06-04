package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.ArrayList;

public interface RestaurantLogic {

    Restaurant getRestaurant(int id);
    ArrayList<Restaurant> getAllRestaurants();

    //Da controllare
    //filtri da aggiungere per ora abbiamo messo solo position che sicuramente andrà messo come primo di tutti
    ArrayList<Restaurant> searchRestaurantByPosition(String position);

}
