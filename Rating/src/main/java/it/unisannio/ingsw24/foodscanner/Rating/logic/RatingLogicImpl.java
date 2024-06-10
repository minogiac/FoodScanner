package it.unisannio.ingsw24.foodscanner.Rating.logic;

import it.unisannio.ingsw24.foodscanner.Rating.persistence.RatingDAO;

public class RatingLogicImpl implements RatingLogic{
    RatingDAO ratingDAO;
    public RatingLogicImpl() {
    ratingDAO = new ratingDAOMongo();
    }

    @Override
    public double getRating(int id, String delivery) {
        return ratingDAO.getRating(id, delivery);
    }

    @Override
    public void updateRating(Rating r,double rating) {
        ratingDAO.updateRating(r, rating);
    }
}
