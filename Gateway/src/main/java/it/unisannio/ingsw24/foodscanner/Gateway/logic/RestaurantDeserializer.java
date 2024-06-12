package it.unisannio.ingsw24.foodscanner.Gateway.logic;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.lang.reflect.Type;
import java.util.ArrayList;
public class RestaurantDeserializer implements JsonDeserializer<Restaurant> {
    @Override
    public Restaurant deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        String jsonString = json.getAsString();
        String[] parts = jsonString.split(", ");

        String name = parts[0].substring(parts[0].indexOf('=') + 1);
        String position = parts[1].substring(parts[1].indexOf('=') + 1);
        int id = Integer.parseInt(parts[2].substring(parts[2].indexOf('=') + 1));
        String delivery;
        if (parts[3].contains("]")) {
            delivery = parts[3].substring(parts[3].indexOf('=') + 1, parts[3].indexOf(']'));
        } else {
            delivery = parts[3].substring(parts[3].indexOf('=') + 1);
        }

        ArrayList<Item> items = new ArrayList<>();
        if (parts[4].contains("[") && parts[4].contains("]")) {
            String itemsString = parts[4].substring(parts[4].indexOf('[') + 1, parts[4].indexOf(']'));
            String[] itemsParts = itemsString.split(", ");
            for (String itemPart : itemsParts) {
                String itemName = itemPart.substring(0, itemPart.lastIndexOf(' '));
                double itemPrice = Double.parseDouble(itemPart.substring(itemPart.lastIndexOf(' ') + 1));
                items.add(new Item(itemName, itemPrice));
            }
        }

        return new Restaurant(name, position, items, id, delivery);
    }
}