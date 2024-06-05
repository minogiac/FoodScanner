package it.unisannio.ingsw24.foodscanner.Login.security;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import it.unisannio.ingsw24.foodscanner.Login.security.MongoAuthUserDetailService;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Arrays;

public class UsersTester {

    public static void main(String[] args) {
        String URI = "mongodb://172.31.6.5:27017";
        MongoClient mongoClient = MongoClients.create(URI);
        MongoDatabase database = mongoClient.getDatabase(MongoAuthUserDetailService.DATABASE_NAME);
        MongoCollection<Document> collection = database.getCollection(MongoAuthUserDetailService.COLLECTION_USERS);

        Document document1 = new Document(MongoAuthUserDetailService.ELEMENT_USERNAME, "admin")
                .append(MongoAuthUserDetailService.ELEMENT_PASSWORD, "password")
                .append(MongoAuthUserDetailService.ELEMENT_ROLE, Arrays.asList("ROLE_ADMIN", "ROLE_USER"));

        collection.insertOne(document1);

        Document document2 = new Document(MongoAuthUserDetailService.ELEMENT_USERNAME, "user")
                .append(MongoAuthUserDetailService.ELEMENT_PASSWORD, "password")
                .append(MongoAuthUserDetailService.ELEMENT_ROLE, Arrays.asList("ROLE_USER"));

        collection.insertOne(document2);

    }
}
