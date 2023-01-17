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
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class ViewLeague extends AppCompatActivity {

    private Button test;
    private Button test2;
    private String leagueSelected;
    FirebaseFirestore db;
    ArrayList<String> leagueMembers;
    ArrayList<String> leagueMembersPoints;
    Map<String,String> league;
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
        league = new HashMap<>();
        //emailID = LoginActivity.getEmail();

        //System.out.println(ListLeagues.leagueMembers);
        //System.out.println(ListLeagues.leagueMemberPoints);
        CreateHashmap();
        System.out.println(league);
        //combine leagueMembers and leagueMemberPoints into hashmap
        //order the hashmap based on points of members
        //hashmap -> listview



        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //System.out.println(leagueSelected);
                System.out.println(ListLeagues.leagueMembers);
            }
        });

        test2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println(ListLeagues.leagueMemberPoints);
                System.out.println(ListLeagues.leagueMemberPoints.size());
                //CreateHashmap();

                //System.out.println(league);
            }
        });


    }

    private void CreateHashmap(){
        for (int i = 0 ; i < ListLeagues.leagueMembers.size(); i++){
            league.put(ListLeagues.leagueMembers.get(i), ListLeagues.leagueMemberPoints.get(i));
        }
    }

}