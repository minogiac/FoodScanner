package it.unisannio.ingsw24.foodscanner.Entities;

import java.util.ArrayList;
import java.util.Objects;

public abstract class Restaurant {
    String name;
    String position;
    ArrayList<Item> items;
    String id;


    public Restaurant(String name, String position, ArrayList<Item> items,String id) {
        this.name = name;
        this.position = position;
        this.items = items;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean equals(Object restaurant) {
        if(this == restaurant)
            return true;
        if(restaurant == null||getClass() != restaurant.getClass())
            return false;
        Restaurant restaurant1 = (Restaurant)restaurant;
        return this.id.equals(restaurant1.id);
    }

    public int hashCode(){
        return Objects.hash(name,position,id);
    }

    public String toString(){
        return "Restaurant [name=" + name + ", position=" + position + ", id=" + id + "]";
    }
}
