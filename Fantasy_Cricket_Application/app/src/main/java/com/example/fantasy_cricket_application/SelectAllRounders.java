package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class SelectAllRounders extends AppCompatActivity {

    FirebaseFirestore db;
    //private Button selectAR;
    private ListView allRounderLV;
    private ArrayList<Player> players = new ArrayList<>();
    private ArrayAdapter<Player> adapter;
    private String emailID = RegisterActivity.getEmailID();
    private String allRounderSelected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_allrounders);

        allRounderLV = findViewById(R.id.allroundersLV);
        //selectBatsman = findViewById(R.id.selectBatsman);
        db = FirebaseFirestore.getInstance();
        allRounderSelected = getIntent().getStringExtra("allRounderSelected");
        adapter = new ArrayAdapter<Player>(
                this,
                android.R.layout.simple_list_item_1,
                new ArrayList<Player>()
        );

        db.collection("playersAllRounders").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    Player p = qdoc.toObject(Player.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        allRounderLV.setAdapter(adapter);
        allRounderLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String p = allRounderLV.getItemAtPosition(i).toString();
                p = p.replaceAll("\\s.*", "");
                Toast.makeText(SelectAllRounders.this, "Player added", Toast.LENGTH_SHORT).show();
                db.collection("teams").document(emailID).update(allRounderSelected,p);
                Intent startIntent = new Intent(SelectAllRounders.this, CreateTeam.class);
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

    }
}