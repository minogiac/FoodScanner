package it.unisannio.ingsw24.foodscanner.Gateway.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogic;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogicImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GatewayLogicTest {
    public static void main(String[] args) {
        // Creare alcuni oggetti Restaurant



        RestaurantLogic logic = new RestaurantLogicImpl();
        Map<Restaurant, Integer> restaurants = logic.bindRestaurantTime(logic.getAllRestaurants());

        // Creare un oggetto GatewayLogicImpl e chiamare il metodo belloToString
        GatewayLogicImpl gatewayLogic = new GatewayLogicImpl();
        String result = gatewayLogic.belloToString(restaurants);

        // Stampare il risultato
        System.out.println(result);
    }
}