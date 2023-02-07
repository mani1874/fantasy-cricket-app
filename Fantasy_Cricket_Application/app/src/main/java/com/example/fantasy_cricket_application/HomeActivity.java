package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.wifi.hotspot2.pps.HomeSp;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private Button logout;
    private Button createLeagueBtn;
    private Button joinLeague;
    private Button scoutPicks;
    private Button pickTeam;
    private Button transfers;
    private Button viewLeagueBtn;
    private Button viewGWPointsBtn;
    private TextView loggedNameTV;
    private TextView gwPoints;
    private TextView overallPoints;
    private TextView avgPoints;
    private String strGWPoints;
    private String strOverallPoints;
    private String strAvgPoints;
    FirebaseFirestore db;
    public static ArrayList<String> playersList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        this.setTitle("Home"); //setting title
        createLeagueBtn = findViewById(R.id.createLeagueBtn);
        logout = findViewById(R.id.logoutButton);
        joinLeague = findViewById(R.id.joinLeague);
        scoutPicks = findViewById(R.id.scoutPicks);
        pickTeam = findViewById(R.id.pickTeamBtn);
        transfers = findViewById(R.id.transfersBtn);
        viewLeagueBtn = findViewById(R.id.viewLeagueBtn);
        viewGWPointsBtn = findViewById(R.id.viewGWPointsBtn);
        loggedNameTV = findViewById(R.id.loggedName);
        gwPoints = findViewById(R.id.gwPointsTV);
        overallPoints = findViewById(R.id.overallPointsTV);
        avgPoints = findViewById(R.id.avgPointsTV);
        db = FirebaseFirestore.getInstance();
        playersList = new ArrayList<String>();

        db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                IntermediatePage.budget = ds.getString("teamBudget");
                strGWPoints = ds.getString("gwPoints");
                strOverallPoints = ds.getString("overallPoints");
                gwPoints.setText(strGWPoints);
                overallPoints.setText(strOverallPoints);
            }
        });

        db.collection("user").document("bC23QwohqghsECqq2w6T").get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                strAvgPoints = ds.getString("gwAverage");
                avgPoints.setText(strAvgPoints);
            }
        });

        String homeMsg = "Logged in as: " + LoginActivity.getEmail();
        loggedNameTV.setText(homeMsg);

        viewGWPointsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, ViewGWPoints.class));
                finish();
            }
        });//random comment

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
                Toast.makeText(HomeActivity.this, "yet to be implemented", Toast.LENGTH_SHORT).show();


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

        viewLeagueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, ListLeagues.class));
                finish();
            }
        });

        populateArray();

    }

   private void populateArray(){
       db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
           @Override
           public void onComplete(@NonNull Task<DocumentSnapshot> task) {
               DocumentSnapshot ds = task.getResult();
               playersList.add(ds.getString("allRounder1"));
               playersList.add(ds.getString("allRounder2"));
               playersList.add(ds.getString("allRounder3"));
               playersList.add(ds.getString("batsmen1"));
               playersList.add(ds.getString("batsmen2"));
               playersList.add(ds.getString("batsmen3"));
               playersList.add(ds.getString("batsmen4"));
               playersList.add(ds.getString("bowler1"));
               playersList.add(ds.getString("bowler2"));
               playersList.add(ds.getString("bowler3"));
               playersList.add(ds.getString("wicketKeeper"));
           }
       });
   }

}