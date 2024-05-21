package it.unisannio.ingsw24.foodscanner.usershandler.persistence;

import it.unisannio.ingsw24.foodscanner.Entities.User;
import java.util.List;

public interface UserDAO {
    String DATABASE_NAME = "foodscanner";
    String COLLECTION_USERS = "users";
    String ELEMENT_NAME = "name";
    String ELEMENT_SURNAME = "surname";
    String ELEMENT_USERNAME = "username";
    String ELEMENT_PASSWORD = "password";

    boolean dropDB();
    boolean createDB();
    String createUser(User user);
    User getUserByUsername(String username);
    List<User> getAllUsers();
    User updateUser(User user);
    boolean deleteUser(String username);
    boolean closeConnection();
}
