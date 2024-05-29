package it.unisannio.ingsw24.restaurant.persistence;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.Entities.User;
import org.bson.Document;


import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class RestaurantDAOMongo implements RestaurantDAO {

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public RestaurantDAOMongo() {
        mongoClient = MongoClients.create("mongodb://172.31.6.5:27017");
        database = mongoClient.getDatabase(DATABASE_NAME);
        collection = database.getCollection(COLLECTION_USERS);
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
            database.createCollection(COLLECTION_USERS);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ArrayList<Restaurant> getAllRestaurants() {
        ArrayList<Restaurant> restaurants = new ArrayList<>();
        for (Document doc : collection.find()) {
            ArrayList<Item> itemList = new ArrayList<>();
            List<Document> itemsDocs = (List<Document>) doc.get(ELEMENT_ITEMS);
            if (itemsDocs != null) {
                for (Document itemDoc : itemsDocs) {
                    Item item = new Item(itemDoc.getString("name"),itemDoc.getDouble("price"));
                    itemList.add(item);
                }
            }
            Restaurant restaurant = new Restaurant(
            doc.getString(ELEMENT_NAME),
            doc.getString(ELEMENT_POSITION),
                    itemList,
                    doc.getInteger(ELEMENT_ID));

            restaurants.add(restaurant);
        }
        return restaurants;
    }


    @Override
    public boolean closeConnection() {
        return false;
    }
}
