package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.ArrayList;
import java.util.Map;

public interface RestaurantSorter {
    public Map<Restaurant, Integer> sort(Map<Restaurant, Integer> rests);
}
