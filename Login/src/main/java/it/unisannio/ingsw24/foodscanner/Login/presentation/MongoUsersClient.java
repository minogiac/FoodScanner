package it.unisannio.ingsw24.foodscanner.Login.presentation;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import it.unisannio.ingsw24.foodscanner.Entities.User;
import it.unisannio.ingsw24.foodscanner.Login.persistence.UserDAOMongo;

import java.util.List;

public class MongoUsersClient {
    public static void main(String[] args) {

        // Prova stampa oggetti presi dal Db mongo in oggetti java stampati in output.

        UserDAOMongo persone = new UserDAOMongo();

        List<User> listautenti = persone.getAllUsers();

        // Prove stampa utenti nel Db
        System.out.println(listautenti.get(listautenti.size()-1).toString());

        
    }
}
