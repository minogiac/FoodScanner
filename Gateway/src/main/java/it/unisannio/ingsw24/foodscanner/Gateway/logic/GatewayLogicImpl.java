package it.unisannio.ingsw24.foodscanner.Gateway.logic;

import com.google.gson.GsonBuilder;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import okhttp3.*;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GatewayLogicImpl implements GatewayLogic{
    private final String loginAddress;
    private final String registrationAddress;

    public GatewayLogicImpl() {
        String loginHost = System.getenv("LOGIN_HOST");
        String loginPort = System.getenv("LOGIN_PORT");
        if (loginHost == null) {
            loginHost = "127.0.0.1";
        }
        if (loginPort == null) {
            loginPort = "8083";
        }
        loginAddress = "http://" + loginHost + ":" + loginPort + "/rest/restaurants/";
        String registrationHost = System.getenv("REGISTRATION_HOST");
        String registrationPort = System.getenv("REGISTRATION_PORT");
        if (registrationHost == null) {
            registrationHost = "localhost";
        }
        if (registrationPort == null) {
            registrationPort = "8081";
        }
        registrationAddress = "http://" + registrationHost + ":" + registrationPort + "/rest/registration/";


    }

    @Override
    public Restaurant getRestaurant(int id) {
        try {
            String URL = String.format(loginAddress + id);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200 ){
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
            String URL = String.format(loginAddress);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200 ){
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            System.out.println(body);
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(Restaurant.class, new RestaurantDeserializer());
            Gson customGson = gsonBuilder.create();
            Type type = new TypeToken<Map<Restaurant, Integer>>() {}.getType();
            Map<Restaurant, Integer> map = customGson.fromJson(body, type);
            return map;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByPosition(String position) {
        try {
            String URL = String.format(loginAddress + "position/" + position);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200 ){
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            Map<Restaurant, Integer> map = gson.fromJson(body, new TypeToken<Map<Restaurant, Integer>>() {}.getType());
            return map;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByItem(String position, String item) {
        try {
            String URL = String.format(loginAddress + "position/" + position + "/item/" + item);
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200 ){
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            Map<Restaurant, Integer> map = gson.fromJson(body, new TypeToken<Map<Restaurant, Integer>>() {}.getType());
            return map;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;

    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByPositionAndPrice(String position) {
        try {
            String URL = String.format(loginAddress + "position/" + position + "/price");
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200 ){
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            Map<Restaurant, Integer> map = gson.fromJson(body, new TypeToken<Map<Restaurant, Integer>>() {}.getType());
            return map;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;

    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByPositionAndTime(String position) {
        try {
            String URL = String.format(loginAddress + "position/" + position + "/time");
            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(URL)
                    .get()
                    .build();
            Response response = client.newCall(request).execute();
            if (response.code() != 200 ){
                return null;
            }
            Gson gson = new Gson();
            String body = response.body().string();
            Map<Restaurant, Integer> map = gson.fromJson(body, new TypeToken<Map<Restaurant, Integer>>() {}.getType());
            return map;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;

    }

    @Override
    public Map<Restaurant, Integer> getRestaurantsByItemAndTime(String position,String item) {try {
        String URL = String.format(loginAddress + "position/" + position + "/item/" + item + "/time");
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(URL)
                .get()
                .build();
        Response response = client.newCall(request).execute();
        if (response.code() != 200 ){
            return null;
        }
        Gson gson = new Gson();
        String body = response.body().string();
        Map<Restaurant, Integer> map = gson.fromJson(body, new TypeToken<Map<Restaurant, Integer>>() {}.getType());
        return map;
    } catch (IOException e) {
        e.printStackTrace();
    }
        return null;

    }

    public Map<Restaurant, Integer> getRestaurantsByItemAndPrice(String position,String item) {try {
        String URL = String.format(loginAddress + "position/" + position + "/item/" + item + "/price");
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(URL)
                .get()
                .build();
        Response response = client.newCall(request).execute();
        if (response.code() != 200 ){
            return null;
        }
        Gson gson = new Gson();
        String body = response.body().string();
        Map<Restaurant, Integer> map = gson.fromJson(body, new TypeToken<Map<Restaurant, Integer>>() {}.getType());
        return map;
    } catch (IOException e) {
        e.printStackTrace();
    }
        return null;

    }
}