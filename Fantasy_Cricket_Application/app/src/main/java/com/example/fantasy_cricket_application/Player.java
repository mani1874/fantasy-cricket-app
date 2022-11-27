package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;

public class Player {

    private String name;
    private String club;
    private String price;

    public Player(){
    }

    public Player(String name, String club, String price){
        this.name = name;
        this.club = club;
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setClub(String club) {
        this.club = club;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getClub() {
        return club;
    }

    public String getPrice() {
        return price;
    }

    @NonNull
    @Override
    public String toString() {
        return this.name + "   " + this.club + "   " + this.price + "   ";
    }
}

