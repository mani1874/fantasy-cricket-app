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
import android.widget.ImageView;
import android.widget.ListView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

//This is where the users can view the list of leagues they are currently competing in
public class ListLeagues extends AppCompatActivity {

    private ListView leaguesLV;
    private ArrayAdapter<String> leaguesAdapter;
    ArrayList<String> leagueNames;
    public static ArrayList<String> leagueMembers;
    public static ArrayList<String> leagueMemberPoints;
    private Button homeBackBtn;
    private Button view;
    private ImageButton refreshLeague;
    FirebaseFirestore db;
    private String emailID;
    private String p;
    private String code;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_leagues);
        this.setTitle("Select a league to view");
        leaguesLV = findViewById(R.id.leaguesLV);
        db = FirebaseFirestore.getInstance();
        emailID = LoginActivity.getEmail();
        homeBackBtn = findViewById(R.id.homeViewLeagueBtn);
        view = findViewById(R.id.viewBtn);
        refreshLeague = findViewById(R.id.refreshLeagueBtn);
        leagueNames = new ArrayList<>();
        leagueMembers = new ArrayList<>();
        leagueMemberPoints = new ArrayList<>();

        refreshLeague.setEnabled(false);
        view.setEnabled(false);

        //declare an adapter variable so that the list of leagues can be displayed in a list view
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
                leagueNames = (ArrayList<String>) documentSnapshot.get("leagues");  //retrieve the list of leagues
                System.out.println(leagueNames);
                leaguesAdapter.addAll(leagueNames);
            }
        });

        leaguesLV.setAdapter(leaguesAdapter); //set the list view's adapter

        //the user can select a league to view
        leaguesLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                refreshLeague.setEnabled(true);
                p = leaguesLV.getItemAtPosition(i).toString();
                db.collection("leagues").whereEqualTo("leagueName", p).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                        leagueMembers = (ArrayList<String>) documentSnapshot.get("members");
                        code = (String) documentSnapshot.get("code");
                    }
                });
            }
        });

        homeBackBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ListLeagues.this, HomeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        //refresh the rankings of the selected league to view
        refreshLeague.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    PopulateLeagueMemberPoints();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        //takes the user to a screen where they can view the league
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent startIntent = new Intent(ListLeagues.this, ViewLeague.class);
                startIntent.putExtra("leagueSelected", p);
                startIntent.putExtra("code", code);
                startActivity(startIntent);
                finish();
            }
        });

    }

    private void PopulateLeagueMemberPoints() throws InterruptedException {
        for (String member:leagueMembers){
            Thread.sleep(500);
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