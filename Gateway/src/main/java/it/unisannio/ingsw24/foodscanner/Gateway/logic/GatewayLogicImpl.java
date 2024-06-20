package it.unisannio.ingsw24.foodscanner.Gateway.logic;

import com.fasterxml.jackson.databind.util.JSONPObject;
import com.google.gson.GsonBuilder;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.MyUser;
import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantSorterByPrice;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantSorterByTime;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.SortByPrice;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.SortByTime;
import jakarta.ws.rs.core.UriBuilder;
import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GatewayLogicImpl implements GatewayLogic {
    private final String restaurantAddress;
    private final String ratingAddress;
    private RestaurantSorterByTime sorterTime;
    private RestaurantSorterByPrice sorterPrice;

    public GatewayLogicImpl() {
        sorterTime = new SortByTime();
        sorterPrice = new SortByPrice();
        String restaurantHost = System.getenv("RESTAURANT_HOST");
        String restaurantPort = System.getenv("RESTAURANT_PORT");
        if (restaurantHost == null) {
            restaurantHost = "127.0.0.1";
        }
        if (restaurantPort == null) {
            restaurantPort = "8083";
        }
        restaurantAddress = "http://" + restaurantHost + ":" + restaurantPort + "/rest/restaurants/";
        String ratingHost = System.getenv("RATING_HOST");
        String ratingPort = System.getenv("RATING_PORT");
        if (ratingHost == null) {
            ratingHost = "127.0.0.1";
        }
        if (ratingPort == null) {
            ratingPort = "8082";
        }
        ratingAddress = "http://" + ratingHost + ":" + ratingPort + "/rest/rating/";


    }

    @Override
    public Restaurant getRestaurant(int id) {
        try {
            String URL = String.format(restaurantAddress + id);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            Restaurant restaurant = gson.fromJson(body, Restaurant.class);
            return restaurant;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;

    }

    @Override
    public Map<Restaurant, Integer> getAllRestaurants() {
        try {
            String URL = String.format(restaurantAddress);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }

            String body = response.body().string();
            //System.out.println(body);
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Integer>>(){}.getType();
            Map<String, Integer> stringMap = gson.fromJson(body, type);
            //System.out.println("Stringmap=" + stringMap);

            Map<Restaurant, Integer> restaurantMap = new HashMap<>();
            for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
                Restaurant restaurant = stringToRestaurant(entry.getKey());
                //System.out.println(restaurant);
                restaurantMap.put(restaurant, entry.getValue());
            }
            //System.out.println("Mappa ristoranti" + restaurantMap);
            return restaurantMap;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByPosition(String position) {
        try {
            String URL = String.format(restaurantAddress+"position/"+position);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }

            String body = response.body().string();
            //System.out.println(body);
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Integer>>(){}.getType();
            Map<String, Integer> stringMap = gson.fromJson(body, type);
            //System.out.println("Stringmap=" + stringMap);

            Map<Restaurant, Integer> restaurantMap = new HashMap<>();
            for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
                Restaurant restaurant = stringToRestaurant(entry.getKey());
                //System.out.println(restaurant);
                restaurantMap.put(restaurant, entry.getValue());
            }
            //System.out.println("Mappa ristoranti" + restaurantMap);
            return restaurantMap;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByItem(String position, String item) {
        try {
            String URL = String.format(restaurantAddress+"position/"+position+"/item/"+item);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }

            String body = response.body().string();
            //System.out.println(body);
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Integer>>(){}.getType();
            Map<String, Integer> stringMap = gson.fromJson(body, type);
            //System.out.println("Stringmap=" + stringMap);

            Map<Restaurant, Integer> restaurantMap = new HashMap<>();
            for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
                Restaurant restaurant = stringToRestaurant(entry.getKey());
                //System.out.println(restaurant);
                restaurantMap.put(restaurant, entry.getValue());
            }
            //System.out.println("Mappa ristoranti" + restaurantMap);
            return restaurantMap;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    @Override
    public Map<Restaurant, Integer> getRestaurantsByPositionAndTime(String position) {
        try {
            String URL = String.format(restaurantAddress + "position/" + position  + "/time");
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }

            String body = response.body().string();
            System.out.println(body);
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Integer>>(){}.getType();
            Map<String, Integer> stringMap = gson.fromJson(body, type);
            //System.out.println("Stringmap=" + stringMap);

            Map<Restaurant, Integer> restaurantMap = new HashMap<>();
            for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
                Restaurant restaurant = stringToRestaurant(entry.getKey());
                //System.out.println(restaurant);
                restaurantMap.put(restaurant, entry.getValue());
            }
            restaurantMap=sorterTime.sort(restaurantMap);
            //System.out.println("Mappa ristoranti" + restaurantMap);
            return restaurantMap;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByItemAndTime(String position, String item) {
        try {
            String URL = String.format(restaurantAddress+"position/"+position+"/item/"+item+"/time");
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }

            String body = response.body().string();
            //System.out.println(body);
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Integer>>(){}.getType();
            Map<String, Integer> stringMap = gson.fromJson(body, type);
            //System.out.println("Stringmap=" + stringMap);

            Map<Restaurant, Integer> restaurantMap = new HashMap<>();
            for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
                Restaurant restaurant = stringToRestaurant(entry.getKey());
                //System.out.println(restaurant);
                restaurantMap.put(restaurant, entry.getValue());
            }
            restaurantMap=sorterTime.sort(restaurantMap);
            //System.out.println("Mappa ristoranti" + restaurantMap);
            return restaurantMap;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Map<Restaurant, Integer> getRestaurantsByItemAndPrice(String position, String item) {
        try {
            String URL = String.format(restaurantAddress+"position/"+position+"/item/"+item+"/price");
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }

            String body = response.body().string();
            //System.out.println(body);
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Integer>>(){}.getType();
            Map<String, Integer> stringMap = gson.fromJson(body, type);
            //System.out.println("Stringmap=" + stringMap);

            Map<Restaurant, Integer> restaurantMap = new HashMap<>();
            for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
                Restaurant restaurant = stringToRestaurant(entry.getKey());
                //System.out.println(restaurant);
                restaurantMap.put(restaurant, entry.getValue());
            }
            restaurantMap=sorterPrice.sort(restaurantMap,item);
            //System.out.println("Mappa ristoranti" + restaurantMap);
            return restaurantMap;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Rating getRating(int id, String delivery) {
        try {
            String URL = String.format(ratingAddress + "?id=" + id + "&delivery=" + delivery);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200) {
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            Rating rating = gson.fromJson(body, Rating.class);
            return rating;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;


    }



    @Override
    public String belloToString(Map<Restaurant, Integer> restaurants) {
        List<Map<String, Object>> list = new ArrayList<>();
        for (Map.Entry<Restaurant, Integer> entry : restaurants.entrySet()) {
            String restaurantString = entry.getKey().toString();
            String restaurantName = restaurantString.split(",")[0].split("=")[1]; // Estrae il nome del ristorante
            String deliveryName = restaurantString.split(",")[3].split("=")[1]; // Estrae il nome del delivery
            String items = restaurantString.split("Items:\\[")[1].split("\\]")[0]; // Estrae gli items

            Map<String, Object> map = new HashMap<>();
            map.put("Ristorante", restaurantName);
            map.put("Delivery", deliveryName);
            map.put("Prodotti disponibili", items);
            map.put("Tempo stimato", entry.getValue());

            list.add(map);
        }
        return new Gson().toJson(list);
    }

    private Restaurant stringToRestaurant(String restaurantString) {
        // Split the string into parts
        String[] parts = restaurantString.split(", ");
        /*for (String s : parts) {
            System.out.println(s);
        }*/

        // Extract the restaurant data from the parts
        String name = parts[0].split(":")[2];
        //System.out.println(name);
        String position = parts[1].split(":")[1];
        //System.out.println(position);
        int id = Integer.parseInt(parts[2].split(":")[1]);
        //System.out.println(id);
        String delivery = parts[3].split(":")[1];
        delivery=delivery.split("\\.")[0];
        delivery = delivery.replace(".", ".\n");

        //System.out.println("Delivery" + delivery);



        // Extract the items string
        String itemsString = restaurantString.split("Items:\\[")[1].split("\\]")[0];
        //System.out.println("ItemString=" + itemsString);

        // Split the items string into individual item strings
        String[] itemStrings = itemsString.split(", ");
        for(String s: itemStrings){
            System.out.println(s);
        }

        // Create a list to hold the items
        ArrayList<Item> items = new ArrayList<>();

        // For each item string, create a new Item object and add it to the list
        for (String itemString : itemStrings) {
            int lastSpaceIndex = itemString.lastIndexOf(" ");
            String itemName = itemString.substring(0, lastSpaceIndex);
            double itemPrice = Double.parseDouble(itemString.substring(lastSpaceIndex + 1));
            items.add(new Item(itemName, itemPrice));
        }


        // Create a new Restaurant object with the extracted data
        Restaurant res= new Restaurant(name, position, items, id, delivery);
        //System.out.println(res.getItems());
        return res;
    }


    }