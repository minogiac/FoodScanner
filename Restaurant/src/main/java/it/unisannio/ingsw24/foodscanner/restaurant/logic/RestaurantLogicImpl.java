package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAOMongo;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.Random;

public class RestaurantLogicImpl implements RestaurantLogic {

    RestaurantDAO restaurantDAO;
    RestaurantSorter sorter;


    public RestaurantLogicImpl() {
        restaurantDAO = new RestaurantDAOMongo();
        sorter = new SortByTime();
    }

    @Override
    public Restaurant getRestaurant(int id) {
        return restaurantDAO.getAllRestaurants().get(id);
    }

    @Override
    public ArrayList<Restaurant> getAllRestaurants() {
        return restaurantDAO.getAllRestaurants();
    }

    @Override
    public ArrayList<Restaurant> searchRestaurantByPosition(String position) {
        return restaurantDAO.searchRestaurantsByPosition(position);
    }

    @Override
    public ArrayList<Restaurant> searchRestaurantByItem(String position, String item) {
        ArrayList<Restaurant> restaurants = searchRestaurantByPosition(position);
        ArrayList<Restaurant> filteredRestaurants = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            for (Item item1 : restaurant.getItems()) {
                if(item1.getItemName().toLowerCase().contains(item.toLowerCase()))
                    filteredRestaurants.add(restaurant);
            }
            }
        return filteredRestaurants;
        }

    @Override
    public ArrayList<Restaurant> orderByPrice(ArrayList<Restaurant> restaurants,String item) {
        ArrayList<Restaurant> orderedRestaurants = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {

        }
        return orderedRestaurants;
    }

    @Override
    public Map<Restaurant, Integer> bindRestaurantTime(ArrayList<Restaurant> restaurants) {
        TreeMap<Restaurant, Integer> map = new TreeMap<>();
        int min=4, max=18;
        Random random = new Random();
        for (Restaurant restaurant : restaurants)
            map.put(restaurant, (random.nextInt(max - min) + min)*5);
        return map;
    }

    @Override
    public Map<Restaurant, Integer> sortRestaurantTime(Map<Restaurant, Integer> rests) {
        return sorter.sort(rests);
    }
}