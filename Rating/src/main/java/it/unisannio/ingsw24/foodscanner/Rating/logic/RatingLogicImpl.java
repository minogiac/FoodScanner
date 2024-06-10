package it.unisannio.ingsw24.foodscanner.Rating.logic;

import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Rating.persistence.RatingDAO;
import it.unisannio.ingsw24.foodscanner.Rating.persistence.RatingDAOMongo;

public class RatingLogicImpl implements RatingLogic{
    RatingDAO ratingDAO;
    public RatingLogicImpl() {
    ratingDAO = new RatingDAOMongo();
    }

    @Override
    public Rating getRating(int id, String delivery) {
        return ratingDAO.getRating(id, delivery);
    }

    @Override
    public String updateRating(int id,String delivery, double rating) {
        return ratingDAO.updateRating(id,delivery, rating);
    }
}
