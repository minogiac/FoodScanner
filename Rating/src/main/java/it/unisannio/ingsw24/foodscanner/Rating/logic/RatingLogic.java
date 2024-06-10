package it.unisannio.ingsw24.foodscanner.Rating.logic;


import it.unisannio.ingsw24.foodscanner.Entities.Rating;

public interface RatingLogic {
    Rating getRating(int id, String delivery);
    String updateRating(int id,String delivery, double rating);
}
