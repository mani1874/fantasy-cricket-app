package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SelectBatsmen extends AppCompatActivity {

    FirebaseFirestore db;
    //private Button selectBatsman;
    private ListView batsmenLV;
    private ArrayList<Player> players = new ArrayList<>();
    private ArrayAdapter<Player> adapter;
    private String emailID = RegisterActivity.getEmailID();
    private String batsmenSelected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_batsmen);
        batsmenLV = findViewById(R.id.batsmenLV);
        //selectBatsman = findViewById(R.id.selectBatsman);
        db = FirebaseFirestore.getInstance();
        batsmenSelected = getIntent().getStringExtra("batsmenSelected");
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
        batsmenLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String p = batsmenLV.getItemAtPosition(i).toString();
                p = p.replaceAll("\\s.*", "");
                Toast.makeText(SelectBatsmen.this, "Player added", Toast.LENGTH_SHORT).show();
                db.collection("teams").document(emailID).update(batsmenSelected,p);
                Intent startIntent = new Intent(SelectBatsmen.this, CreateTeam.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        //selectBatsman.setOnClickListener(new View.OnClickListener() {
            //@Override
            //public void onClick(View view) {
                //Toast.makeText(SelectBatsmen.this, batsmenSelected, Toast.LENGTH_SHORT).show();
                //Intent startIntent = new Intent(SelectBatsmen.this, CreateTeam.class);
                //startIntent.putExtra("batsmenSelected", batsmenSelected);
                //startActivity(startIntent);
                //finish();
            //}
        //});

    }

}

//random comment