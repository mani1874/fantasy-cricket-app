package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class ViewLeague extends AppCompatActivity {

    private Button test;
    private Button test2;
    private String leagueSelected;
    FirebaseFirestore db;
    ArrayList<String> leagueMembers;
    ArrayList<String> leagueMembersPoints;
    Map<String,Integer> league;
    ArrayList<String> leagueArray;
    private ListView leagueLV;
    private ArrayAdapter<String> leagueAdapter;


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
        leagueArray = new ArrayList<>();
        leagueLV = findViewById(R.id.leagueLV);
        leagueAdapter = new ArrayAdapter<String>(
                this,
                R.layout.textcenter,
                R.id.leagueNameTV,
                new ArrayList<String>()
        );


        //System.out.println(ListLeagues.leagueMembers);
        //System.out.println(ListLeagues.leagueMemberPoints);
        CreateHashmap();
        //System.out.println(league);

        List<Map.Entry<String,Integer>> list = new ArrayList<>(league.entrySet());
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                return e2.getValue()- e1.getValue();
            }
        });


        for (int i=0; i<list.size(); i++){
            String temp = (Integer.toString(i+1)) + "    " + list.get(i).toString();
            leagueArray.add(temp);
        }
        //System.out.println(leagueArray);
        leagueAdapter.addAll(leagueArray);
        leagueLV.setAdapter(leagueAdapter);


        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<Map.Entry<String,Integer>> list = new ArrayList<>(league.entrySet());
                Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
                    @Override
                    public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                        return e2.getValue()- e1.getValue();
                    }
                });
            }
        });

        test2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println(ListLeagues.leagueMemberPoints);
                System.out.println(ListLeagues.leagueMemberPoints.size());
            }
        });


    }

    private void CreateHashmap(){
        for (int i = 0 ; i < ListLeagues.leagueMembers.size(); i++){
            league.put(ListLeagues.leagueMembers.get(i), Integer.parseInt(ListLeagues.leagueMemberPoints.get(i)));
        }
    }

}