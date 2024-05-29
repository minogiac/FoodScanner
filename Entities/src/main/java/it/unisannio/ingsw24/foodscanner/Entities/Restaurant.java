package it.unisannio.ingsw24.foodscanner.Entities;

import java.util.ArrayList;
import java.util.Objects;

public  class Restaurant {
    String name;
    String position;
    ArrayList<Item> items;
    int id;


    public Restaurant(String name, String position, ArrayList<Item> items,int id) {
        this.name = name;
        this.position = position;
        this.items = items;
        this.id = id;
    }

    public Restaurant(){ }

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

    public void setItems(ArrayList<Item> items) {
        this.items = items;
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
        return "Restaurant [name=" + name + ", position=" + position + ", id=" + id + "] \n" + this.items +'\n';

    }
}
