package it.unisannio.ingsw24.foodscanner.Entities;

public class Item {

    String name;
    double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public Item(){ }

    public String getItemName() {
        return name;
    }

    public double getItemPrice() {
        return price;
    }

    public void setItemName(String name) {
        this.name = name;
    }

    public void setItemPrice(double price) {
        this.price = price;
    }

    public String toString(){
        return this.name+ ' '+ this.price;
    }

}
