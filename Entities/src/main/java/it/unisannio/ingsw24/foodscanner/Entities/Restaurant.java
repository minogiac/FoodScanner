package it.unisannio.ingsw24.foodscanner.Entities;

import java.util.ArrayList;
import java.util.Objects;

public  class Restaurant implements Comparable<Restaurant> {
    String name;
    String position;
    ArrayList<Item> itemList;
    int id;
    String delivery;

    public Restaurant(String name, String position, ArrayList<Item> items,int id,String delivery) {
        this.name = name;
        this.position = position;
        this.itemList = items;
        this.id = id;
        this.delivery = delivery;
    }

    public Restaurant(){ }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDelivery() {
        return delivery;
    }

    public void setDelivery(String delivery) {
        this.delivery = delivery;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public ArrayList<Item> getItems() {
        return itemList;
    }

    public void setItems(ArrayList<Item> items) {
        this.itemList = items;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean equals(Object restaurant) {
        if(this == restaurant)
            return true;
        if(restaurant == null||getClass() != restaurant.getClass())
            return false;
        Restaurant restaurant1 = (Restaurant)restaurant;
        return this.id==restaurant1.id;
    }

    public int hashCode(){
        return Objects.hash(name,position,id);
    }

    public String toString(){
        StringBuilder itemsString = new StringBuilder();
        for (Item item : this.itemList) {
            itemsString.append(item.toString()).append(", ");
        }
        // Remove the last comma and space
        if (itemsString.length() > 0) {
            itemsString.setLength(itemsString.length() - 2);
        }
        return "Restaurant: [name=" + name + ", position=" + position + ", id=" + id + ", delivery=" + delivery + "]\n Items:[" + itemsString + "]";
    }
    @Override
    public int compareTo(Restaurant o) {
        return this.hashCode() - o.hashCode();
    }
}
