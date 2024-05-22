package it.unisannio.ingsw24.foodscanner.Login.logic;

import it.unisannio.ingsw24.foodscanner.Entities.User;

import java.util.ArrayList;

public interface AccessLogic {
    ArrayList<User> login(String name, String surname, String username, String password);


}
