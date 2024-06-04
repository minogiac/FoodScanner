package it.unisannio.ingsw24.foodscanner.restaurant.persistence;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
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

    private static Restaurant restaurantFromDocument(Document doc) {
        ArrayList<Item> itemList = new ArrayList<>();
        List<Document> itemsDocs = (List<Document>) doc.get(ELEMENT_ITEMS);
        if (itemsDocs != null) {
            for (Document itemDoc : itemsDocs) {
                Item item = new Item(itemDoc.getString("name"),itemDoc.getDouble("price"));
                itemList.add(item);
            }
        }
        return new Restaurant(
                doc.getString(ELEMENT_NAME),
                doc.getString(ELEMENT_POSITION),
                itemList,
                doc.getInteger(ELEMENT_ID),
                doc.getString(ELEMENT_DELIVERY));
    }

    private static Document restaurantToDocument(Restaurant restaurant){
        return new Document(ELEMENT_NAME,restaurant.getName())
                .append(ELEMENT_POSITION,restaurant.getPosition())
                .append(ELEMENT_ITEMS,restaurant.getItems())
                .append(ELEMENT_ID,restaurant.getId())
                .append(ELEMENT_DELIVERY,restaurant.getName());
    }

    public Long getNextId() {
        Document result = collection.find().sort(new Document(ELEMENT_ID, -1)).first();
        if (result == null) {
            return 1L;
        }
        return result.getLong(ELEMENT_ID) + 1;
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
            restaurants.add(restaurantFromDocument(doc));
        }
        return restaurants;
    }

    @Override
    public boolean closeConnection() {
        return false;
    }

    @Override
    public ArrayList<Restaurant> searchRestaurantsByPosition(String position) {
        ArrayList<Restaurant> restaurants= new ArrayList<>();
        for(Document document:this.collection.find(eq(ELEMENT_POSITION,position))){
            Restaurant r= restaurantFromDocument(document);
            restaurants.add(r);
        }
        return restaurants;
    }
}
