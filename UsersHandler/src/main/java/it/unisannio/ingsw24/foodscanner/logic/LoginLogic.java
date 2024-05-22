package it.unisannio.ingsw24.foodscanner.logic;

import it.unisannio.ingsw24.foodscanner.Entities.User;

import java.util.ArrayList;

public interface LoginLogic {
    ArrayList<User> login(String name, String surrname, String username, String password);


}
