package it.unisannio.ingsw24.foodscanner.Login.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.Entities.User;

import java.util.ArrayList;
import java.util.Map;

public interface LoginLogic {
    User getUser(String username);

    ArrayList<Restaurant> getAllRestaurants();

    ArrayList<Restaurant> searchRestaurantByPosition(String position);

    ArrayList<Restaurant> searchRestaurantByItem(String position,String item);

    ArrayList<Restaurant> orderByPrice(ArrayList<Restaurant> restaurants, String item);//da implementare ancora

    Map<Restaurant,Integer> bindRestaurantTime(ArrayList<Restaurant> restaurants);

    Map<Restaurant, Integer> sortRestaurantTime(Map<Restaurant, Integer> rests);
}
