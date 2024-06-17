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

    Map<Restaurant, Integer> sortRestaurantsByPrice(Map<Restaurant,Integer> rests,String item);//da implementare ancora

    Map<Restaurant,Integer> bindRestaurantTime(ArrayList<Restaurant> restaurants);

    Map<Restaurant, Integer> sortRestaurantsByTime(Map<Restaurant, Integer> rests);

}
