package it.unisannio.ingsw24.foodscanner.Rating.logic;


public interface RatingLogic {
    double getRating(int id, String delivery);
    void updateRating(int id,String delivery, double rating);
}
