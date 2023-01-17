package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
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
    public static ArrayList<String> leagueMembers;
    public static ArrayList<String> leagueMemberPoints;
    private Button view;
    private ImageButton refreshLeague;
    FirebaseFirestore db;
    private String emailID;
    private String p;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_leagues);

        leaguesLV = findViewById(R.id.leaguesLV);
        db = FirebaseFirestore.getInstance();
        emailID = LoginActivity.getEmail();
        view = findViewById(R.id.viewBtn);
        refreshLeague = findViewById(R.id.refreshLeagueBtn);
        leagueNames = new ArrayList<>();
        leagueMembers = new ArrayList<>();
        leagueMemberPoints = new ArrayList<>();

        refreshLeague.setEnabled(false);
        view.setEnabled(false);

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
                refreshLeague.setEnabled(true);
                p = leaguesLV.getItemAtPosition(i).toString();
                System.out.println(p);
                db.collection("leagues").whereEqualTo("leagueName", p).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                        leagueMembers = (ArrayList<String>) documentSnapshot.get("members");
                    }
                });

                //System.out.println(leagueMembers);
                //Intent startIntent = new Intent(ListLeagues.this, ViewLeague.class);
                //startIntent.putExtra("leagueSelected", p);
                //startActivity(startIntent);
                //finish();

            }
        });

        refreshLeague.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopulateLeagueMemberPoints();
            }
        });

        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //System.out.println(leagueMemberPoints);
                Intent startIntent = new Intent(ListLeagues.this, ViewLeague.class);
                startIntent.putExtra("leagueSelected", p);
                startActivity(startIntent);
                finish();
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
                    leagueMemberPoints.add(points);
                }
            });
        }
        view.setEnabled(true);
    }

}