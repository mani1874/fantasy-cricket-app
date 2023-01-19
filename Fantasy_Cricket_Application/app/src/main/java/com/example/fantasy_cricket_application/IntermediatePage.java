package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class IntermediatePage extends AppCompatActivity {

    private Button createTeam;
    private EditText teamName;
    String emailID;
    //public static String budget = "100";
    public static String budget;
    public static String cost = "0";
    public static String testPrice;
    private FirebaseFirestore db;
    Map<String,Object> team = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intermediate_page);
        this.setTitle("Birmingham Premier Fantasy League");
        createTeam = findViewById(R.id.createTeam);
        teamName = findViewById(R.id.teamNameEditText);
        emailID = getIntent().getStringExtra("emailID");
        budget = "100";
        db = FirebaseFirestore.getInstance();
        team.put("allRounder1", "select");
        team.put("allRounder2", "select");
        team.put("allRounder3","select");
        team.put("batsmen1", "select");
        team.put("batsmen2", "select");
        team.put("batsmen3", "select");
        team.put("batsmen4", "select");
        team.put("bowler1", "select");
        team.put("bowler2", "select");
        team.put("bowler3", "select");
        team.put("teamBudget","100");
        team.put("captainName", "select");
        team.put("tripleCaptain", "false");
        team.put("tripleCaptainPlayed","0");
        team.put("doublePoints","false");
        team.put("doublePointsPlayed","0");
        team.put("wicketKeeper", "select");
        team.put("gwPoints", "0");
        team.put("overallPoints", "0");
        team.put("freeHitPlayed", "0");

        createTeam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (teamName.getText().toString().isEmpty()){
                    Toast.makeText(IntermediatePage.this, "Please enter a team name", Toast.LENGTH_SHORT).show();
                    return;
                }
                //Toast.makeText(IntermediatePage.this, "team added", Toast.LENGTH_SHORT).show();
                team.put("teamName",teamName.getText().toString());
                db.collection("teams").document(emailID).set(team);
                Intent startIntent = new Intent(IntermediatePage.this, CreateTeam.class);
                //startIntent.putExtra("emailID", emailID);
                startActivity(startIntent);
                finish();
            }
        });
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public static String getBudget() {
        return budget;
    }
}