package it.unisannio.ingsw24.foodscanner.restaurant.persistence;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

public interface RestaurantDAO {
    String DATABASE_NAME1 = "Alfonsino";
    String COLLECTION_USERS1 = "AlfonsinoRestaurants";
    String DATABASE_NAME2 = "Consegnam";
    String COLLECTION_USERS2 = "ConsegnamRestaurants";
    String ELEMENT_NAME = "name";
    String ELEMENT_ID = "id";
    String ELEMENT_POSITION = "position";
    String ELEMENT_ITEMS ="items";
    String ELEMENT_DELIVERY = "delivery";

    boolean dropDB();

    boolean createDB();

    ArrayList<Restaurant> getAllRestaurants();

    boolean closeConnection();
}
