package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TeamOfWeek extends AppCompatActivity {

    private Button generateBtn;
    private Button teamBack;
    private TextView teamBat1;
    private TextView teamBat2;
    private TextView teamBat3;
    private TextView teamBat4;
    private TextView teamBowl1;
    private TextView teamBowl2;
    private TextView teamBowl3;
    private TextView teamWK;
    private TextView teamAR1;
    private TextView teamAR2;
    private TextView teamAR3;
    private ImageView b1;
    FirebaseFirestore db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_of_week);
        this.setTitle("Scout's team of the week");
        generateBtn = findViewById(R.id.generateBtn);
        teamBack = findViewById(R.id.teamBack);
        teamBat1 = findViewById(R.id.teamBat1TV);
        teamBat2 = findViewById(R.id.teamBat2TV);
        teamBat3 = findViewById(R.id.teamBat3TV);
        teamBat4 = findViewById(R.id.teamBat4TV);
        teamBowl1 = findViewById(R.id.teamBowl1TV);
        teamBowl2 = findViewById(R.id.teamBowl2TV);
        teamBowl3 = findViewById(R.id.teamBowl3TV);
        teamWK = findViewById(R.id.teamWKTV);
        teamAR1 = findViewById(R.id.teamAR1TV);
        teamAR2 = findViewById(R.id.teamAR2TV);
        teamAR3 = findViewById(R.id.teamAR3TV);
        //b1 = findViewById(R.id.b1);
        //b1.setColorFilter(Color.rgb(0,0,255));
        db = FirebaseFirestore.getInstance();



        generateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //System.out.println(HomeActivity.highestValueDocumentIDsARs);
                teamBat1.setText(HomeActivity.highestValueDocumentIDsPlayers.get(0));
                teamBat2.setText(HomeActivity.highestValueDocumentIDsPlayers.get(1));
                teamBat3.setText(HomeActivity.highestValueDocumentIDsPlayers.get(2));
                teamBat4.setText(HomeActivity.highestValueDocumentIDsPlayers.get(3));
                teamBowl1.setText(HomeActivity.highestValueDocumentIDsBowlers.get(0));
                teamBowl2.setText(HomeActivity.highestValueDocumentIDsBowlers.get(1));
                teamBowl3.setText(HomeActivity.highestValueDocumentIDsBowlers.get(2));
                teamWK.setText(HomeActivity.highestValueDocumentIDsWKs.get(0));
                teamAR1.setText((HomeActivity.highestValueDocumentIDsARs.get(0)));
                teamAR2.setText((HomeActivity.highestValueDocumentIDsARs.get(1)));
                teamAR3.setText((HomeActivity.highestValueDocumentIDsARs.get(2)));
            }
        });

        teamBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(TeamOfWeek.this, HomeActivity.class));
                finish();
            }
        });

    }
}