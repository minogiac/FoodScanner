package it.unisannio.ingsw24.foodscanner.Entities;

public class Rating {
    String delivery;
    int id;
    double rating;
    int counterRating;

    public Rating(int id, double rating, String delivery, int counterRating) {
        this.id = id;
        this.rating = rating;
        this.delivery = delivery;
        this.counterRating = counterRating;
    }

    public Rating() {}

    public String getDelivery() {
        return delivery;
    }

    public int getId() {
        return id;
    }

    public double getRating() {
        return rating;
    }

    public int getCounterRating() {
        return counterRating;
    }

    public void setDelivery(String delivery) {
        this.delivery = delivery;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setCounterRating(int counterRating) {
        this.counterRating = counterRating;
    }

    public String toString() {
        return "Rating{" +
                "delivery='" + delivery + '\'' +
                ", id=" + id +
                ", rating=" + String.format("%.1f",rating) +
                ", counterRating=" + counterRating +
                '}';
    }
}
