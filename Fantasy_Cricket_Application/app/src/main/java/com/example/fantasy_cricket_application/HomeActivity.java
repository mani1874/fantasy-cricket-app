package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.wifi.hotspot2.pps.HomeSp;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    private Button logout;
    private Button createLeagueBtn;
    private Button joinLeague;
    private Button scoutPicks;
    private Button pickTeam;
    private Button transfers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        createLeagueBtn = findViewById(R.id.createLeagueBtn);
        logout = findViewById(R.id.logoutButton);
        joinLeague = findViewById(R.id.joinLeague);
        scoutPicks = findViewById(R.id.scoutPicks);
        pickTeam = findViewById(R.id.pickTeamBtn);
        transfers = findViewById(R.id.transfersBtn);

        createLeagueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, CreateLeague.class));
                finish();
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(HomeActivity.this, "Logged out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(HomeActivity.this, MainActivity.class));
                finish();
            }
        });

        joinLeague.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, JoinLeague.class));
                finish();
            }
        });

        scoutPicks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            }
        });

        pickTeam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, SelectTeam.class));
                finish();
            }
        });

        transfers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, TransfersPage.class));
                finish();
            }
        });

    }
}