package it.unisannio.ingsw24.foodscanner.registration;

import it.unisannio.ingsw24.foodscanner.Entities.MyUser;
import it.unisannio.ingsw24.foodscanner.Login.persistence.UserDAO;
import it.unisannio.ingsw24.foodscanner.Login.persistence.UserDAOMongo;
import it.unisannio.ingsw24.foodscanner.registration.presentation.RegistrationService;

import java.util.ArrayList;

public class TestRegistrationMain {
    public static void main(String[] args){
    ArrayList<String> r = new ArrayList<>();
        ArrayList<String> role = new ArrayList<>();

        role.add("USER_ROLE");

       MyUser u= new MyUser("peppe","squalo","peppe","password",role);
       UserDAO us= new UserDAOMongo();
       us.createUser(u);
    }
}
