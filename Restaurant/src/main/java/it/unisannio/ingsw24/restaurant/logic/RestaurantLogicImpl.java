package it.unisannio.ingsw24.restaurant.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAO;
import it.unisannio.ingsw24.restaurant.persistence.RestaurantDAOMongo;

import java.util.ArrayList;

public class RestaurantLogicImpl implements RestaurantLogic {

    RestaurantDAO restaurantDAO;

    public RestaurantLogicImpl(RestaurantDAO restaurantDAO) {
        restaurantDAO = new RestaurantDAOMongo();
    }


    @Override
    public Restaurant getRestaurant(int id) {
        return restaurantDAO.getAllRestaurants().get(id);
    }

    @Override
    public ArrayList<Restaurant> getAllRestaurant() {
        return restaurantDAO.getAllRestaurants();
    }

    @Override
    public ArrayList<Restaurant> searchRestaurantByPosition(String position) {
        //qui avevamo provato a fare il metodo senza implementarlo nel Dao ma non funziona così,
        //quindi penso che lo dovremo fare anche nel dao
        ArrayList<Restaurant> filteredRestaurants = new ArrayList<>();
        ArrayList<Restaurant> restaurants = restaurantDAO.getAllRestaurants();
        for(Restaurant restaurant : restaurants) {
            if(restaurant.getPosition().equals(position)) {
                filteredRestaurants.add(restaurant);
            }
        }
        return filteredRestaurants;
    }

}
