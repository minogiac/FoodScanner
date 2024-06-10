package it.unisannio.ingsw24.foodscanner.Login.persistence;

import it.unisannio.ingsw24.foodscanner.Entities.MyUser;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.util.List;

public interface UserDAO {
    String DATABASE_NAME = "Users";
    String COLLECTION_USERS = "users";
    String ELEMENT_NAME = "name";
    String ELEMENT_SURNAME = "surname";
    String ELEMENT_USERNAME = "username";
    String ELEMENT_PASSWORD = "password";
    String ELEMENT_ROLES = "roles";
    

    boolean dropDB();
    boolean createDB();
    String createUser(MyUser user);
    MyUser getUserByUsername(String username);
    List<MyUser> getAllUsers();
    MyUser updateUser(MyUser user);
    boolean deleteUser(String username);
    boolean closeConnection();
}
