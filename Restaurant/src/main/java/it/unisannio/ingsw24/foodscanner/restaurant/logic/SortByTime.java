package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogicImpl;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogic;

import java.util.*;

public class SortByTime implements RestaurantSorter{
    RestaurantLogic logic;

    public SortByTime() {
        logic = new RestaurantLogicImpl();
    }


    @Override
    public ArrayList<Restaurant> sort(ArrayList<Restaurant> restaurants) {
        TreeMap<Restaurant, Integer> rests = logic.bindRestaurantTime(restaurants);

        // Creare un comparator che ordina in base ai valori
        Comparator<Map.Entry<Restaurant, Integer>> valueComparator = new Comparator<Map.Entry<Restaurant,Integer>>() {
            @Override
            public int compare(Map.Entry<Restaurant, Integer> e1, Map.Entry<Restaurant, Integer> e2) {
                return e1.getValue().compareTo(e2.getValue());
            }
        };

        // Creare una lista di entries e ordinare la lista
        List<Map.Entry<Restaurant, Integer>> listOfEntries = new ArrayList<Map.Entry<Restaurant, Integer>>(rests.entrySet());
        Collections.sort(listOfEntries, valueComparator);

        // Creare una nuova lista di ristoranti ordinati
        ArrayList<Restaurant> sortedRestaurants = new ArrayList<>();
        for(Map.Entry<Restaurant, Integer> entry : listOfEntries){
            System.out.println(entry.getKey().getName() + " : " + entry.getValue());
            sortedRestaurants.add(entry.getKey());
        }

        return sortedRestaurants;
    }
}
