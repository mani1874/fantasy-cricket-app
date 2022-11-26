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

public class SelectBowlers extends AppCompatActivity {

    FirebaseFirestore db;
    private ListView bowlersLV;
    private ArrayList<Player> players = new ArrayList<>();
    private ArrayAdapter<Player> adapter;
    private String emailID = RegisterActivity.getEmailID();
    private String bowlerSelected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_bowlers);

        bowlersLV = findViewById(R.id.bowlerLV);
        db = FirebaseFirestore.getInstance();
        bowlerSelected = getIntent().getStringExtra("bowlerSelected");
        adapter = new ArrayAdapter<Player>(
                this,
                android.R.layout.simple_list_item_1,
                new ArrayList<Player>()
        );

        db.collection("playersBowlers").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    Player p = qdoc.toObject(Player.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        bowlersLV.setAdapter(adapter);
        bowlersLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String p = bowlersLV.getItemAtPosition(i).toString();
                p = p.replaceAll("\\s.*", "");
                Toast.makeText(SelectBowlers.this, "Player added", Toast.LENGTH_SHORT).show();
                db.collection("teams").document(emailID).update(bowlerSelected,p);
                Intent startIntent = new Intent(SelectBowlers.this, CreateTeam.class);
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

    }
}