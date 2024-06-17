package it.unisannio.ingsw24.foodscanner.restaurant.persistence;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import it.unisannio.ingsw24.foodscanner.Entities.Item;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class RestaurantDAOMongo implements RestaurantDAO {

    private MongoClient mongoClient;
    private MongoDatabase database1;
    private MongoDatabase database2;
    private List<MongoCollection<Document>> collections;

    public RestaurantDAOMongo() {
        mongoClient = MongoClients.create("mongodb://172.31.6.5:27017");
        database1 = mongoClient.getDatabase(DATABASE_NAME1);
        database2 = mongoClient.getDatabase(DATABASE_NAME2);
        collections = Arrays.asList(database1.getCollection(COLLECTION_USERS1), database2.getCollection(COLLECTION_USERS2));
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
        Document result = null;
        for (MongoCollection<Document> collection : collections) {
            Document temp = collection.find().sort(new Document(ELEMENT_ID, -1)).first();
            if (result == null || (temp != null && temp.getLong(ELEMENT_ID) > result.getLong(ELEMENT_ID))) {
                result = temp;
            }
        }
        if (result == null) {
            return 1L;
        }
        return result.getLong(ELEMENT_ID) + 1;
    }

    @Override
    public boolean dropDB() {
        try {
            database1.drop();
            database2.drop();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean createDB() {
        try {
            database1.createCollection(COLLECTION_USERS1);
            database2.createCollection(COLLECTION_USERS2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ArrayList<Restaurant> getAllRestaurants() {
        ArrayList<Restaurant> restaurants = new ArrayList<>();
        for (MongoCollection<Document> collection : collections) {
            for (Document doc : collection.find()) {
                restaurants.add(restaurantFromDocument(doc));
            }
        }
        return restaurants;
    }

    @Override
    public boolean closeConnection() {
        mongoClient.close();
        return true;
    }
}