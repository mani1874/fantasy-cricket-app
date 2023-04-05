package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.net.wifi.hotspot2.pps.HomeSp;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//This class displays the user's data and implements the basic functionality of buttons which correspond to the app features
public class HomeActivity extends AppCompatActivity {

    private Button logout;
    private Button createLeagueBtn;
    private Button joinLeague;
    private Button scoutPicks;
    private Button pickTeam;
    private Button transfers;
    private Button viewLeagueBtn;
    private Button viewGWPointsBtn;
    private Button fixturesBtn;
    private Button playerStatsBtn;
    private TextView loggedNameTV;
    private TextView gwPoints;
    private TextView overallPoints;
    private TextView avgPoints;
    private TextView gwNoTV;
    private TextView gwDeadlineTV;
    private String strGWPoints;
    private String strOverallPoints;
    private String strAvgPoints;
    public static String gwNo;
    FirebaseFirestore db;
    CollectionReference collectionReferenceBatsmen, collectionReferenceBowlers, collectionReferenceWKs, collectionReferenceARs;
    static List<String> highestValueDocumentIDsPlayers;
    static List<String> highestValueDocumentIDsBowlers;
    static List<String> highestValueDocumentIDsWKs;
    static List<String> highestValueDocumentIDsARs;
    public static ArrayList<String> playersList;
    public static ArrayList<String> playersListUnderscore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        this.setTitle("Home");
        createLeagueBtn = findViewById(R.id.createLeagueBtn);
        logout = findViewById(R.id.logoutButton);
        joinLeague = findViewById(R.id.joinLeague);
        scoutPicks = findViewById(R.id.scoutPicks);
        pickTeam = findViewById(R.id.pickTeamBtn);
        transfers = findViewById(R.id.transfersBtn);
        viewLeagueBtn = findViewById(R.id.viewLeagueBtn);
        viewGWPointsBtn = findViewById(R.id.viewGWPointsBtn);
        fixturesBtn = findViewById(R.id.fixturesBtn);
        playerStatsBtn = findViewById(R.id.playerStatsBtn);
        loggedNameTV = findViewById(R.id.loggedName);
        gwPoints = findViewById(R.id.gwPointsTV);
        overallPoints = findViewById(R.id.overallPointsTV);
        avgPoints = findViewById(R.id.avgPointsTV);
        gwNoTV = findViewById(R.id.gwNoTV);
        gwDeadlineTV = findViewById(R.id.gwDeadlineTV);
        db = FirebaseFirestore.getInstance();
        highestValueDocumentIDsPlayers = new ArrayList<>();
        highestValueDocumentIDsBowlers = new ArrayList<>();
        highestValueDocumentIDsWKs = new ArrayList<>();
        highestValueDocumentIDsARs = new ArrayList<>();
        collectionReferenceBatsmen = db.collection("players");
        collectionReferenceBowlers = db.collection("playersBowlers");
        collectionReferenceWKs = db.collection("playersWKs");
        collectionReferenceARs = db.collection("playersAllRounders");

        playersList = new ArrayList<String>();
        playersListUnderscore = new ArrayList<String>();

        db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                IntermediatePage.budget = ds.getString("teamBudget");
                strGWPoints = ds.getString("gwPoints"); //retrieving the user's gw points tally
                strOverallPoints = ds.getString("overallPoints"); //retrieving the user's overall points tally
                gwPoints.setText(strGWPoints);
                overallPoints.setText(strOverallPoints);
            }
        });

        //displaying the gameweek deadline
        db.collection("user").document("bC23QwohqghsECqq2w6T").get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                strAvgPoints = ds.getString("gwAverage");
                gwNo = ds.getString("gameweekNo");
                String temp1 = "Gameweek " + Integer.toString(Integer.parseInt(gwNo)+1);
                gwNoTV.setText(temp1);
                avgPoints.setText(strAvgPoints);
                String temp;

                if (Integer.parseInt(gwNo) == 0){
                    temp = "Next gameweek deadline @ " + ds.getString("gw1Deadline");
                    gwDeadlineTV.setText(temp);
                }

                else if (Integer.parseInt(gwNo) == 1){
                    temp = "Next gameweek deadline @ " + ds.getString("gw2Deadline");
                    gwDeadlineTV.setText(temp);
                }

                else if (Integer.parseInt(gwNo) == 2){
                    temp = "Next gameweek deadline @ " + ds.getString("gw3Deadline");
                    gwDeadlineTV.setText(temp);
                }

                else{
                    temp = "Next gameweek deadline @ " + ds.getString("gw4Deadline");
                    gwDeadlineTV.setText(temp);
                }

            }
        });

        String homeMsg = "Logged in as: " + LoginActivity.getEmail();
        loggedNameTV.setText(homeMsg);


        viewGWPointsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, ViewGWPoints.class));
                finish();
            }
        });

        createLeagueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, CreateLeague.class));
                finish();
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(HomeActivity.this, "Logged out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(HomeActivity.this, MainActivity.class));
                finish();
            }
        });

        joinLeague.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, JoinLeague.class));
                finish();
            }
        });

        scoutPicks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BatsmenTOW();
                BowlersTOW();
                WicketKeepersTOW();
                AllRoundersTOW();
                startActivity(new Intent(HomeActivity.this, TeamOfWeek.class));
                finish();
            }
        });

        pickTeam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, SelectTeam.class));
                finish();
            }
        });

        transfers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, TransfersPage.class));
                finish();
            }
        });

        viewLeagueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, ListLeagues.class));
                finish();
            }
        });

        fixturesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BatsmenTOW();
                BowlersTOW();
                WicketKeepersTOW();
                AllRoundersTOW();
                startActivity(new Intent(HomeActivity.this, Fixtures.class));
                finish();
            }
        });

        playerStatsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialogBox();
            }
        });

        populateArray();

    }

    //gets a list of the user's current team
   private void populateArray(){
       db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
           @Override
           public void onComplete(@NonNull Task<DocumentSnapshot> task) {
               DocumentSnapshot ds = task.getResult();
               playersList.add((ds.getString("allRounder1").replaceAll("_"," ")));
               playersListUnderscore.add(ds.getString("allRounder1"));
               playersList.add((ds.getString("allRounder2")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("allRounder2"));
               playersList.add((ds.getString("allRounder3").replaceAll("_"," ")));
               playersListUnderscore.add(ds.getString("allRounder3"));
               playersList.add((ds.getString("batsmen1")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("batsmen1"));
               playersList.add((ds.getString("batsmen2")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("batsmen2"));
               playersList.add((ds.getString("batsmen3")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("batsmen3"));
               playersList.add((ds.getString("batsmen4")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("batsmen4"));
               playersList.add((ds.getString("bowler1")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("bowler1"));
               playersList.add((ds.getString("bowler2")).replaceAll("_"," "));
               playersListUnderscore.add(ds.getString("bowler2"));
               playersList.add((ds.getString("bowler3").replaceAll("_"," ")));
               playersListUnderscore.add(ds.getString("bowler3"));
               playersList.add((ds.getString("wicketKeeper").replaceAll("_"," ")));
               playersListUnderscore.add(ds.getString("wicketKeeper"));
           }
       });
   }

   //works out the 4 highest achieving batsmen of the previous gameweek
   private void BatsmenTOW(){
       collectionReferenceBatsmen.get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
           @Override
           public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
               List<DocumentSnapshot> documentSnapshots = queryDocumentSnapshots.getDocuments();
               Collections.sort(documentSnapshots, new Comparator<DocumentSnapshot>() {
                   @Override
                   public int compare(DocumentSnapshot document1, DocumentSnapshot document2) {
                       return document2.getLong("numPoints").compareTo(document1.getLong("numPoints"));
                   }
               });

               for (int i = 0; i < 4 && i < documentSnapshots.size(); i++) {
                   highestValueDocumentIDsPlayers.add(documentSnapshots.get(i).getId());
               }
           }

       });
   }

   //works out the 3 highest performing bowlers of the previous gameweek
   private void BowlersTOW(){
       collectionReferenceBowlers.get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
           @Override
           public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
               List<DocumentSnapshot> documentSnapshots = queryDocumentSnapshots.getDocuments();
               Collections.sort(documentSnapshots, new Comparator<DocumentSnapshot>() {
                   @Override
                   public int compare(DocumentSnapshot document1, DocumentSnapshot document2) {
                       return document2.getLong("numPoints").compareTo(document1.getLong("numPoints"));
                   }
               });

               for (int i = 0; i < 3 && i < documentSnapshots.size(); i++) {
                   highestValueDocumentIDsBowlers.add(documentSnapshots.get(i).getId());
               }
           }

       });
   }

   //works out the highest performing wicketkeeper of the previous gameweek
   private void WicketKeepersTOW(){
       collectionReferenceWKs.get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
           @Override
           public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
               List<DocumentSnapshot> documentSnapshots = queryDocumentSnapshots.getDocuments();
               Collections.sort(documentSnapshots, new Comparator<DocumentSnapshot>() {
                   @Override
                   public int compare(DocumentSnapshot document1, DocumentSnapshot document2) {
                       return document2.getLong("numPoints").compareTo(document1.getLong("numPoints"));
                   }
               });

               for (int i = 0; i < 1 && i < documentSnapshots.size(); i++) {
                   highestValueDocumentIDsWKs.add(documentSnapshots.get(i).getId());
               }
           }

       });
   }

   //works out the 3 highest performing all-rounders of the previous gameweek
   private void AllRoundersTOW(){
       collectionReferenceARs.get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
           @Override
           public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
               List<DocumentSnapshot> documentSnapshots = queryDocumentSnapshots.getDocuments();
               Collections.sort(documentSnapshots, new Comparator<DocumentSnapshot>() {
                   @Override
                   public int compare(DocumentSnapshot document1, DocumentSnapshot document2) {
                       return document2.getLong("numPoints").compareTo(document1.getLong("numPoints"));
                   }
               });

               for (int i = 0; i < 3 && i < documentSnapshots.size(); i++) {
                   highestValueDocumentIDsARs.add(documentSnapshots.get(i).getId());
               }
           }

       });
   }

   private void ShowDialogBox(){
        Dialog statsDialog = new Dialog(HomeActivity.this);
        statsDialog.setCancelable(true);
        statsDialog.setContentView(R.layout.stats_dialog);

        Button openersBtn = statsDialog.findViewById(R.id.openersInfoBtn);
        Button playerStats = statsDialog.findViewById(R.id.playerStatsDialogBtn);

        openersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, Openers.class));
                finish();
            }
        });

        playerStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomeActivity.this, PlayerStats.class));
                finish();
            }
        });

        statsDialog.show();
   }

}