package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class SelectBatsmen extends AppCompatActivity {

    FirebaseFirestore db;
    private Button selectBatsman;
    private ListView batsmenLV;
    private ArrayList<Player> players = new ArrayList<>();
    private ArrayAdapter<Player> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_batsmen);
        batsmenLV = findViewById(R.id.batsmenLV);
        selectBatsman = findViewById(R.id.selectBatsman);
        db = FirebaseFirestore.getInstance();
        adapter = new ArrayAdapter<Player>(
                this,
                android.R.layout.simple_list_item_1,
                new ArrayList<Player>()
        );

        db.collection("players").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    Player p = qdoc.toObject(Player.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        batsmenLV.setAdapter(adapter);

    }
}