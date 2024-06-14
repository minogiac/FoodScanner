package it.unisannio.ingsw24.foodscanner.Entities;

import java.util.ArrayList;

public class MyUser {
    private String name;
    private String surname;
    private String username;
    private String password;
    private ArrayList<String> roles;

    public MyUser(String name, String surname, String username, String password, ArrayList<String> roles) {
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.password = password;
        this.roles = roles;
    }
    public MyUser(){

    }

    public String getName() {return name; }

    public String getSurname() { return surname; }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {this.name = name; }

    public void setSurname(String surname) {this.surname = surname; }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ArrayList<String> getRoles() {
        return roles;
    }

    public void setRoles(ArrayList<String> roles) {
        this.roles = roles;
    }


    public String toString(){
        return this.name+"\n"+this.surname+"\n"+this.username+"\n"+this.password+'\n'+this.roles;
    }
}
