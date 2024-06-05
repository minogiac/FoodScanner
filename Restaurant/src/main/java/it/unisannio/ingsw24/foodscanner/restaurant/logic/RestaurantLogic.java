package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public interface RestaurantLogic {

    Restaurant getRestaurant(int id);

    ArrayList<Restaurant> getAllRestaurants();

    ArrayList<Restaurant> searchRestaurantByPosition(String position);

    ArrayList<Restaurant> searchRestaurantByItem(String position,String item);

    ArrayList<Restaurant> orderByPrice(ArrayList<Restaurant> restaurants, String item);//da implementare ancora

    TreeMap<Restaurant,Integer> bindRestaurantTime(ArrayList<Restaurant> restaurants);
}
