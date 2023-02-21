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
    private Button playerStatsBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_stats);
        this.setTitle("Player Statistics"); //random comment

        batsmenStats = findViewById(R.id.batsmenStatsBtn);
        bowlerStats = findViewById(R.id.bowlerStatsBtn);
        wkStats = findViewById(R.id.WKStatsBtn);
        allRoundersStats = findViewById(R.id.ARStatsBtn);
        playerStatsBack = findViewById(R.id.statsBackBtn);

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

        playerStatsBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(PlayerStats.this, HomeActivity.class));
                finish();
            }
        });

    }
}