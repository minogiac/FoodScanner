package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
<<<<<<< HEAD:Restaurant/src/main/java/it/unisannio/ingsw24/restaurant/logic/RestaurantLogicImpl.java
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAOMongo;
=======
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAOMongo;
>>>>>>> main:Restaurant/src/main/java/it/unisannio/ingsw24/foodscanner/restaurant/logic/RestaurantLogicImpl.java

import java.util.ArrayList;
import java.util.TreeMap;
import java.util.Random;

public class RestaurantLogicImpl implements RestaurantLogic {

    RestaurantDAO restaurantDAO;

    public RestaurantLogicImpl() {
        restaurantDAO = new RestaurantDAOMongo();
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
                if(item1.getItemName().equals(item))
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
    public TreeMap<Restaurant, Integer> sortRestaurantByTime() {
        TreeMap<Restaurant, Integer> sortedRestaurants = new TreeMap<>();
        int min=4, max=24;
        Random random = new Random();
        for (Restaurant restaurant : getAllRestaurants())
            sortedRestaurants.put(restaurant, random.nextInt(((max - min)+1) + min)*5);
        return sortedRestaurants;
    }


}
