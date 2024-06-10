package it.unisannio.ingsw24.foodscanner.Rating.persistence;

import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;

import java.util.ArrayList;

public interface RatingDAO {
    String DATABASE_NAME = "Rating";
    String COLLECTION_RATING = "Rating";
    String ELEMENT_ID = "id";
    String ELEMENT_RATING = "rating";
    String ELEMENT_DELIVERY = "delivery";
    String ELEMENT_COUNTER_RATING = "numofreviews";

    boolean dropDB();

    boolean createDB();

    Rating getRating(int id, String delivery);

    String updateRating(int id, String delivery, double rating);

    boolean closeConnection();


}
