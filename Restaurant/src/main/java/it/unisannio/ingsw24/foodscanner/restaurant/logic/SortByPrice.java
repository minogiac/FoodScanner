package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.*;

public class SortByPrice implements RestaurantSorterByPrice {

    @Override
    public Map<Restaurant, Integer> sort(Map<Restaurant, Integer> rests, String itemName) {
        Comparator<Restaurant> comparator = new Comparator<Restaurant>() {
            @Override
            public int compare(Restaurant r1, Restaurant r2) {
                double price1 = getItemPrice(r1, itemName);
                double price2 = getItemPrice(r2, itemName);

                return Double.compare(price1, price2);
            }

            private double getItemPrice(Restaurant restaurant, String itemName) {
                for (Item item : restaurant.getItems()) {
                    if (item.getItemName().toLowerCase().contains(itemName.toLowerCase())) {
                        return item.getItemPrice();
                    }
                }
                return Double.MAX_VALUE; // If the item is not found, return a high price
            }
        };

        Map<Restaurant, Integer> sortedMap = new TreeMap<>(comparator);
        sortedMap.putAll(rests);
        return sortedMap;
    }
}