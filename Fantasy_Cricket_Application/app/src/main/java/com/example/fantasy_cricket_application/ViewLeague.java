package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class ViewLeague extends AppCompatActivity {

    private Button test;
    private Button test2;
    private String leagueSelected;
    FirebaseFirestore db;
    ArrayList<String> leagueMembers;
    ArrayList<String> leagueMembersPoints;
    //private String emailID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_league);

        test = findViewById(R.id.testButton);
        test2 = findViewById(R.id.testButton2);
        leagueSelected = getIntent().getStringExtra("leagueSelected");
        db = FirebaseFirestore.getInstance();
        leagueMembers = new ArrayList<>();
        leagueMembersPoints = new ArrayList<>();
        //emailID = LoginActivity.getEmail();

        //random comment
        db.collection("leagues").whereEqualTo("leagueName", leagueSelected).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                leagueMembers = (ArrayList<String>) documentSnapshot.get("members");
                PopulateLeagueMemberPoints();
            }
        });

        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //System.out.println(leagueSelected);
                System.out.println(leagueMembers);
            }
        });

        test2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println(leagueMembersPoints);
            }
        });



    }

    private void PopulateLeagueMemberPoints() {
        for (String member:leagueMembers){
            db.collection("teams").document(member).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String points = ds.getString("overallPoints");
                    leagueMembersPoints.add(points);
                }
            });
        }

    }
}