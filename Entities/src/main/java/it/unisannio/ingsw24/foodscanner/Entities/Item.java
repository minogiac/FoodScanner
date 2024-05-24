package it.unisannio.ingsw24.foodscanner.Entities;

public class Item { //questo commento l'ho fatto io

    String name;
    int price; //questo è un altro commento

    public Item(String name, int price) {
        this.name = name;
        this.price = price; //vediamo ora se mi dai fastidio
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

}
