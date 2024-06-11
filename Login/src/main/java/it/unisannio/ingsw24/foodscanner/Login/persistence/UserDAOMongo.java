package it.unisannio.ingsw24.foodscanner.Login.persistence;

import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import it.unisannio.ingsw24.foodscanner.Entities.MyUser;
import org.bson.Document;
import org.springframework.security.core.userdetails.User;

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

    private static MyUser userFromDocument(Document doc) {
        ArrayList<String> roleList = new ArrayList<>();
        List<Document> roleDocs = doc.getList(ELEMENT_ROLES, Document.class);
        if (roleDocs != null) {
            for (Document roleDoc : roleDocs) {
                String role = roleDoc.getString("roles");
                roleList.add(role);
            }
        }
        return new MyUser(
                doc.getString(ELEMENT_NAME),
                doc.getString(ELEMENT_SURNAME),
                doc.getString(ELEMENT_USERNAME),
                doc.getString(ELEMENT_PASSWORD),
                roleList);
    }

    private static Document userToDocument(MyUser user){
        return new Document("_id", user.getUsername())
                .append(ELEMENT_NAME,user.getName())
                .append(ELEMENT_SURNAME,user.getSurname())
                .append(ELEMENT_USERNAME,user.getUsername())
                .append(ELEMENT_PASSWORD,user.getPassword())
                .append(ELEMENT_ROLES,user.getRoles());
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
    public String createUser(MyUser user) {
        try {
            Document userDocument = userToDocument(user);
            this.collection.insertOne(userDocument);
            return user.getUsername();
        } catch (MongoWriteException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public MyUser getUserByUsername(String username) {
        Document doc = collection.find(Filters.eq(ELEMENT_USERNAME, username)).first();
        if (doc != null) {
            List<String> rolesList = (List<String>) doc.get(ELEMENT_ROLES);
            ArrayList<String> roles = new ArrayList<>(rolesList);
            return new MyUser(
                    doc.getString(ELEMENT_NAME),
                    doc.getString(ELEMENT_SURNAME),
                    doc.getString(ELEMENT_USERNAME),
                    doc.getString(ELEMENT_PASSWORD),
                    roles
            );
        }
        return null;
    }

    @Override
    public List<MyUser> getAllUsers() {
        List<MyUser> users = new ArrayList<>();
        for (Document doc : collection.find()) {
            List<String> rolesList = (List<String>) doc.get(ELEMENT_ROLES);
            ArrayList<String> roles = new ArrayList<>(rolesList);
            users.add(new MyUser(
                    doc.getString(ELEMENT_NAME),
                    doc.getString(ELEMENT_SURNAME),
                    doc.getString(ELEMENT_USERNAME),
                    doc.getString(ELEMENT_PASSWORD),
                    roles
            ));
        }
        return users;
    }

    @Override
    public MyUser updateUser(MyUser user) {
        Document updatedDoc = new Document(ELEMENT_NAME, user.getName())
                .append(ELEMENT_SURNAME, user.getSurname())
                .append(ELEMENT_USERNAME, user.getUsername())
                .append(ELEMENT_PASSWORD, user.getPassword())
                .append(ELEMENT_ROLES, user.getRoles());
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
