package com.example.fantasy_cricket_application;

//a class was required to define a cricket player in order to display general player information in a list view
public class CricketPlayer {

    private String name;
    private String club;
    private String price;
    private String gwPoints;

    public CricketPlayer(){
    }

    public CricketPlayer(String name, String club, String price, String gwPoints){
        this.name = name;
        this.club = club;
        this.price = price;
        this.gwPoints = gwPoints;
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

    public void setGwPoints(String gwPoints){
        this.gwPoints = gwPoints;
    }

    public String getName() {
        return name;
    }

    public String getClub() {
        return club;
    }

    public String getPrice(){
        return price;
    }

    public String getGwPoints() {
        return gwPoints;
    }

    @Override
    public String toString() {
        return this.name + "   " + this.club + "   " + this.price + "   " + this.gwPoints;
    }

}
