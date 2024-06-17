package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.*;

public class SortByTime implements RestaurantSorterByTime {

    @Override
    public Map<Restaurant, Integer> sort(Map<Restaurant, Integer> rests) {

        // Creare un comparator che ordina in base ai valori
        Comparator<Map.Entry<Restaurant, Integer>> valueComparator = new Comparator<Map.Entry<Restaurant, Integer>>() {
            @Override
            public int compare(Map.Entry<Restaurant, Integer> e1, Map.Entry<Restaurant, Integer> e2) {
                return e1.getValue().compareTo(e2.getValue());
            }
        };

        // Creare una lista di entries e ordinare la lista
        List<Map.Entry<Restaurant, Integer>> listOfEntries = new ArrayList<Map.Entry<Restaurant, Integer>>(rests.entrySet());
        Collections.sort(listOfEntries, valueComparator);

        // Creare una nuova mappa di ristoranti ordinati
        Map<Restaurant, Integer> sortedRestaurants = new LinkedHashMap<>();
        for (Map.Entry<Restaurant, Integer> entry : listOfEntries) {
            sortedRestaurants.put(entry.getKey(), entry.getValue());
        }

        return sortedRestaurants;
    }
}