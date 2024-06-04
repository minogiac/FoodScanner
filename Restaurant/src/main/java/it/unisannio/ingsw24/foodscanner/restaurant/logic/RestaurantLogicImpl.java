package it.unisannio.ingsw24.foodscanner.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.foodscanner.restaurant.persistence.RestaurantDAOMongo;

import java.util.ArrayList;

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

}
