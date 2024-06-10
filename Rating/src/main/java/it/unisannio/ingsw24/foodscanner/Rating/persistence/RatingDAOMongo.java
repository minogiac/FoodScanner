package it.unisannio.ingsw24.foodscanner.Rating.persistence;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.MyUser;
import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import org.bson.Document;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class RatingDAOMongo implements RatingDAO{
    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public RatingDAOMongo() {
        mongoClient = MongoClients.create("mongodb://172.31.6.5:27017");
        database = mongoClient.getDatabase(DATABASE_NAME);
        collection = database.getCollection(COLLECTION_RATING);
    }

    private static Rating ratingFromDocument(Document doc) {
        return new Rating(
                doc.getInteger(ELEMENT_ID),
                doc.getDouble(ELEMENT_RATING),
                doc.getString(ELEMENT_DELIVERY),
                doc.getInteger(ELEMENT_COUNTER_RATING));
    }

    private static Document ratingToDocument(Rating rating){
        BigDecimal bd = new BigDecimal(Double.toString(rating.getRating()));
        bd = bd.setScale(1, RoundingMode.HALF_UP);
        double roundedRating = bd.doubleValue();
        return new Document("_id", rating.getId())
                .append(ELEMENT_ID,rating.getId())
                .append(ELEMENT_DELIVERY,rating.getDelivery())
                .append(ELEMENT_RATING,roundedRating)
                .append(ELEMENT_COUNTER_RATING,rating.getCounterRating());
    }


    @Override
    public Rating getRating(int id, String delivery) {
        Document doc = collection.find(Filters.and(Filters.eq(ELEMENT_ID, id), Filters.eq(ELEMENT_DELIVERY, delivery))).first();
        if (doc != null) {
            return new Rating(
                    doc.getInteger(ELEMENT_ID),
                    doc.getDouble(ELEMENT_RATING),
                    doc.getString(ELEMENT_DELIVERY),
                    doc.getInteger(ELEMENT_COUNTER_RATING));
        }
        return null;
    }

    @Override
    public String updateRating(int id, String delivery, double rating) {
        Rating oldRating= getRating(id, delivery);
        double newRating= (oldRating.getRating()*oldRating.getCounterRating()+rating)/(oldRating.getCounterRating()+1);
        BigDecimal bd = new BigDecimal(Double.toString(newRating));
        bd = bd.setScale(1, RoundingMode.HALF_UP);
        newRating = bd.doubleValue();
        int newcounter=oldRating.getCounterRating()+1;
        Document updatedDoc = new Document(ELEMENT_ID, oldRating.getId())
                .append(ELEMENT_RATING, newRating)
                .append(ELEMENT_DELIVERY, oldRating.getDelivery())
                .append(ELEMENT_COUNTER_RATING, newcounter);
        collection.replaceOne(Filters.eq(ELEMENT_RATING, oldRating.getRating()),updatedDoc);
        String result = "Rating updated";
        return result;
    }


    @Override
    public boolean dropDB() {
        try {
            database.drop();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean createDB() {
        try {
            database.createCollection(COLLECTION_RATING);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean closeConnection() {
        try {
            mongoClient.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
