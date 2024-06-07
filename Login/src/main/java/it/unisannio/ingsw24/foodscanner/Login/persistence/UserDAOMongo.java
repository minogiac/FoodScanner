package it.unisannio.ingsw24.foodscanner.Login.persistence;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import it.unisannio.ingsw24.foodscanner.Entities.User;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class UserDAOMongo implements UserDAO {

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public UserDAOMongo() {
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
    public String createUser(User user) { //sto scrivendo qua
        try {
            Document doc = new Document(ELEMENT_NAME, user.getName())
                    .append(ELEMENT_SURNAME, user.getSurname())
                    .append(ELEMENT_USERNAME, user.getUsername())
                    .append(ELEMENT_PASSWORD, user.getPassword());

            collection.insertOne(doc);
            return user.getUsername();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public User getUserByUsername(String username) {
        Document doc = collection.find(Filters.eq(ELEMENT_USERNAME, username)).first();
        if (doc != null) {
            return new User(
                    doc.getString(ELEMENT_NAME),
                    doc.getString(ELEMENT_SURNAME),
                    doc.getString(ELEMENT_USERNAME),
                    doc.getString(ELEMENT_PASSWORD)
            );
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        for (Document doc : collection.find()) {
            users.add(new User(
                    doc.getString(ELEMENT_NAME),
                    doc.getString(ELEMENT_SURNAME),
                    doc.getString(ELEMENT_USERNAME),
                    doc.getString(ELEMENT_PASSWORD),

            ));
        }
        return users;
    }

    @Override
    public User updateUser(User user) {
        Document updatedDoc = new Document(ELEMENT_NAME, user.getName())
                .append(ELEMENT_SURNAME, user.getSurname())
                .append(ELEMENT_USERNAME, user.getUsername())
                .append(ELEMENT_PASSWORD, user.getPassword());
        collection.replaceOne(Filters.eq(ELEMENT_USERNAME, user.getUsername()), updatedDoc);
        return user;
    }

    @Override
    public boolean deleteUser(String username) {
        try {
            collection.deleteOne(Filters.eq(ELEMENT_USERNAME, username));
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
