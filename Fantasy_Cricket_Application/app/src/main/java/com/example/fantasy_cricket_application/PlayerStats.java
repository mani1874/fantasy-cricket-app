package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

//this class helps implement the functionality which allows the users to view gameweek stats of the players
public class PlayerStats extends AppCompatActivity {

    private Button batsmenStats;
    private Button bowlerStats;
    private Button wkStats;
    private Button allRoundersStats;
    private Button batsmenGWStats;
    private Button bowlerGWStats;
    private Button allRounderGWStats;
    private Button wkGWStats;
    private Button playerStatsBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_stats);
        this.setTitle("Player Statistics");

        batsmenStats = findViewById(R.id.batsmenStatsBtn);
        bowlerStats = findViewById(R.id.bowlerStatsBtn);
        wkStats = findViewById(R.id.WKStatsBtn);
        allRoundersStats = findViewById(R.id.ARStatsBtn);
        batsmenGWStats = findViewById(R.id.batsmenStatsBtn2);
        bowlerGWStats = findViewById(R.id.bowlerStatsBtn2);
        allRounderGWStats = findViewById(R.id.ARStatsBtn2);
        wkGWStats = findViewById(R.id.WKStatsBtn2);
        playerStatsBack = findViewById(R.id.statsBackBtn);

        if (HomeActivity.gwNo.equals("0")){ //need to know what gameweek we are currently in
            batsmenGWStats.setEnabled(false);
            bowlerGWStats.setEnabled(false);
            allRounderGWStats.setEnabled(false);
            wkGWStats.setEnabled(false);
        }

        //if the user selects to view batsmen general info then they are taken to the relevant screen
        batsmenStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","players");
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view bowler general info then they are taken to the relevant screen
        bowlerStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","playersBowlers");
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view wicketkeeper general info then they are taken to the relevant screen
        wkStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","playersWKs");
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view all-rounder general info then they are taken to the relevant screen
        allRoundersStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","playersAllRounders");
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view batsmen gameweek stats then they are taken to the relevant screen
        batsmenGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewBatsmenGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view bowler gameweek stats then they are taken to the relevant screen
        bowlerGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewBowlerGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view wicketkeeper gameweek stats then they are taken to the relevant screen
        wkGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewWKGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

        //if the user selects to view all-rounder gameweek stats then they are taken to the relevant screen
        allRounderGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewAllRounderGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

        playerStatsBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(PlayerStats.this, HomeActivity.class));
                finish();
            }
        });

    }
}