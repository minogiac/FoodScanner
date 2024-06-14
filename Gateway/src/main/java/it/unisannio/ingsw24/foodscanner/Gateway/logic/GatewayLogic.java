package it.unisannio.ingsw24.foodscanner.Gateway.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.ArrayList;
import java.util.Map;

public interface GatewayLogic {

    Restaurant getRestaurant(int id);

    Map<Restaurant, Integer> getAllRestaurants();

    Map<Restaurant, Integer> getRestaurantsByPosition(String position);

    Map<Restaurant, Integer> getRestaurantsByItem(String position, String item);

    Map<Restaurant, Integer> getRestaurantsByPositionAndPrice(String position);//da implementare ancora

    Map<Restaurant, Integer> getRestaurantsByItemAndTime(String position, String item);

    Map<Restaurant, Integer> getRestaurantsByPositionAndTime(String position);

    Map<Restaurant, Integer> getRestaurantsByItemAndPrice(String position,String item);

    Rating getRating(int id, String delivery);

}
