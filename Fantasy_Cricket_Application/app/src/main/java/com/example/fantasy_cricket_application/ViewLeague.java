package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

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

    private Button homeButton1;
    //private TextView leagueSelTV;
    private String leagueSelected;
    private String code;
    FirebaseFirestore db;
    ArrayList<String> leagueMembers;
    ArrayList<String> leagueMembersPoints;
    Map<String,Integer> league;
    ArrayList<String> leagueArray;
    private ListView leagueLV;
    private ArrayAdapter<String> leagueAdapter;
    private TextView leagueCodeTV;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_league);

        leagueSelected = getIntent().getStringExtra("leagueSelected");
        code = getIntent().getStringExtra("code");
        db = FirebaseFirestore.getInstance();
        homeButton1 = findViewById(R.id.backViewLeagueBtn);
        //leagueSelTV = findViewById(R.id.leagueSelectedTV);
        leagueMembers = new ArrayList<>();
        leagueMembersPoints = new ArrayList<>();
        league = new HashMap<>();
        leagueArray = new ArrayList<>();
        leagueCodeTV = findViewById(R.id.leaguecodeTV);
        leagueCodeTV.setText(code);
        leagueLV = findViewById(R.id.leagueLV);
        leagueAdapter = new ArrayAdapter<String>(
                this,
                R.layout.textleagueview,
                R.id.leaguenameView,
                new ArrayList<String>()
        );
        this.setTitle(leagueSelected);

        CreateHashmap();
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

        leagueAdapter.addAll(leagueArray);
        leagueLV.setAdapter(leagueAdapter);

        homeButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ViewLeague.this, HomeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        //String leagueSel = "You are viewing " + leagueSelected;
        //leagueSelTV.setText(leagueSel);

        leagueLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String p = leagueLV.getItemAtPosition(i).toString();
                String s = (p.split("=")[0]).substring(5);

                if (!(s.equals(LoginActivity.getEmail()))){
                    Intent intent = new Intent(ViewLeague.this, ViewOtherPlayersTeam.class);
                    intent.putExtra("username",s);
                    startActivity(intent);
                    finish();
                }

            }
        });

    }

    private void CreateHashmap(){
        for (int i = 0 ; i < ListLeagues.leagueMembers.size(); i++){
            league.put(ListLeagues.leagueMembers.get(i), Integer.parseInt(ListLeagues.leagueMemberPoints.get(i)));
        }
    }

}