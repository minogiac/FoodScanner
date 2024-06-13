/*package it.unisannio.ingsw24.foodscanner.Entities;

import java.util.ArrayList;
import java.util.List;

public class RestaurantKey {
    private String name;
    private String position;
    private int id;
    private String delivery;
    private List<String> items;

    public Restaurant toRestaurant() {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(this.name);
        restaurant.setPosition(this.position);
        restaurant.setId(this.id);
        restaurant.setDelivery(this.delivery);
        // Qui dovrai convertire la lista di stringhe ⁠ items ⁠ in una lista di oggetti ⁠ Item ⁠
        // restaurant.setItems(convertItems(this.items));
        return restaurant;
    }
    public List<Item> convertItems(List<String> items) {
        List<Item> itemList = new ArrayList<>();
        for (String item : items) {String[] parts = item.split(" ");
            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            itemList.add(new Item(name, price));
        }
        return itemList;
    }
}*/