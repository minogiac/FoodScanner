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
    RestaurantSorterByTime sorterTime;
    RestaurantSorterByPrice sorterPrice;


    public RestaurantLogicImpl() {
        restaurantDAO = new RestaurantDAOMongo();
        sorterTime = new SortByTime();
        sorterPrice = new SortByPrice();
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
        ArrayList<Restaurant> restaurants = restaurantDAO.getAllRestaurants();
        ArrayList<Restaurant> filteredRestaurants = new ArrayList<>();
        for (Restaurant restaurant : restaurants) {
            if(restaurant.getPosition().toLowerCase().contains(position.toLowerCase()))
                filteredRestaurants.add(restaurant);
        }
        return filteredRestaurants;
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
    public Map<Restaurant, Integer> sortRestaurantsByPrice(Map<Restaurant, Integer> rests,String item) {
        return sorterPrice.sort(rests,item);
    }

    @Override
    public Map<Restaurant, Integer> bindRestaurantTime(ArrayList<Restaurant> restaurants) {
        TreeMap<Restaurant, Integer> map = new TreeMap<>();
        int min=4, max=15;
        Random random = new Random();
        for (Restaurant restaurant : restaurants)
            map.put(restaurant, (random.nextInt(max - min) + min)*5);
        return map;
    }

    @Override
    public Map<Restaurant, Integer> sortRestaurantsByTime(Map<Restaurant, Integer> rests) {
        return sorterTime.sort(rests);
    }


}