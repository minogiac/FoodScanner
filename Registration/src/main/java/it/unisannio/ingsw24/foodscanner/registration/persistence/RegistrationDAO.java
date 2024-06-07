package it.unisannio.ingsw24.foodscanner.registration.persistence;



import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.util.ArrayList;

public interface RegistrationDAO {
    String DATABASE_NAME = "security";
    String COLLECTION_USERS = "users";
    String ELEMENT_USERNAME = "username";
    String ELEMENT_PASSWORD = "password";
    String ELEMENT_ROLES = "role";

    boolean dropDB();

    boolean createDB();

    boolean closeConnection();

    String createUser(SecurityProperties.User user);

}
