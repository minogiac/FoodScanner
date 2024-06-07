package it.unisannio.ingsw24.foodscanner.registration.persistence;

import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.util.ArrayList;
import java.util.List;

public class RegistrationDAOMongo implements RegistrationDAO{

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public RegistrationDAOMongo() {
        mongoClient = MongoClients.create("mongodb://172.31.6.5:27017");
        database = mongoClient.getDatabase(DATABASE_NAME);
        collection = database.getCollection(COLLECTION_USERS);
    }



    private static SecurityProperties.User userFromDocument(Document document) {
        List<String> list = document.getList(ELEMENT_ROLES, String.class);
        return new SecurityProperties.User(document.getString(ELEMENT_USERNAME),
                document.getString(ELEMENT_PASSWORD),
                new ArrayList<>(list));
    }

    private static Document userToDocument(SecurityProperties.User maintenance) {
        return new Document(ELEMENT_USERNAME, maintenance.getUsername())
                .append(ELEMENT_PASSWORD, maintenance.getPassword())
                .append(ELEMENT_ROLES, maintenance.getRoles());
    }


    @Override
    public String createUser(MyUser user) {
        try {
            Document carDocument = userToDocument(user);
            this.collection.insertOne(carDocument);
            return user.getUsername();
        } catch (MongoWriteException e) {
            e.printStackTrace();
        }
        return null;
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
    public boolean closeConnection() {
        return false;
    }

    @Override
    public String createUser(SecurityProperties.User user) {
        return "";
    }

}
