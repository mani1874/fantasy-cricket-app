package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class ListLeagues extends AppCompatActivity {

    private ListView leaguesLV;
    private ArrayAdapter<String> leaguesAdapter;
    ArrayList<String> leagueNames;
    FirebaseFirestore db;
    private String emailID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_leagues);

        leaguesLV = findViewById(R.id.leaguesLV);
        db = FirebaseFirestore.getInstance();
        emailID = LoginActivity.getEmail();
        leagueNames = new ArrayList<>();

        leaguesAdapter = new ArrayAdapter<String>(
                this,
                R.layout.textcenter,
                R.id.leagueNameTV,
                new ArrayList<String>()
        );


        db.collection("user").whereEqualTo("email", emailID).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                //List<String> leagueNames = (List<String>) documentSnapshot.get("leagues");
                leagueNames = (ArrayList<String>) documentSnapshot.get("leagues");
                System.out.println(leagueNames);
                leaguesAdapter.addAll(leagueNames);
            }
        });

        leaguesLV.setAdapter(leaguesAdapter);

        leaguesLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String p = leaguesLV.getItemAtPosition(i).toString();
                System.out.println(p);
                Intent startIntent = new Intent(ListLeagues.this, ViewLeague.class);
                startIntent.putExtra("leagueSelected", p);
                startActivity(startIntent);
                finish();

            }
        });

    }
}