package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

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

        if (HomeActivity.gwNo.equals("0")){
            batsmenGWStats.setEnabled(false);
            bowlerGWStats.setEnabled(false);
            allRounderGWStats.setEnabled(false);
            wkGWStats.setEnabled(false);
        }

        batsmenStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","players");
                startActivity(startIntent);
                finish();
            }
        });

        bowlerStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","playersBowlers");
                startActivity(startIntent);
                finish();
            }
        });

        wkStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","playersWKs");
                startActivity(startIntent);
                finish();
            }
        });

        allRoundersStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewPlayerStats.class);
                startIntent.putExtra("positionSelected","playersAllRounders");
                startActivity(startIntent);
                finish();
            }
        });

        batsmenGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewBatsmenGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

        bowlerGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewBowlerGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

        wkGWStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(PlayerStats.this, ViewWKGWStats.class);
                startActivity(startIntent);
                finish();
            }
        });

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