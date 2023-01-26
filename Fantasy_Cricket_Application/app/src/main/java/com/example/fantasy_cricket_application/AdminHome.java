package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;

public class AdminHome extends AppCompatActivity {

    private Button updateBatsmen;
    private Button updateBowlers;
    private Button updateWK;
    private Button updateAR;
    private Button nextGWBtn;
    FirebaseFirestore db;
    ArrayList<String> players;
    ArrayList<String> playersBowlers;
    ArrayList<String> playersWKs;
    ArrayList<String> playersAllRounders;
    private String runs, sixes, fours, twos;
    private String wickets, maidens, wicket_maidens;
    private String catches, stumpings, runOuts, played;
    private String arRuns, arWickets, arCatches;
    private String gwPointsBat;
    private String gwPointsBowlers;
    private String gwPointsWK;
    private String gwPointsAR;
    private String nameBat;
    private String nameBowl;
    private String nameWK;
    private String nameAR;
    public String gameweekNo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        players = new ArrayList<String>(Arrays.asList("playersGW1", "playersGW2", "playersGW3"));
        playersBowlers = new ArrayList<String>(Arrays.asList("playersBowlersGW1", "playersBowlersGW2", "playersBowlersGW3"));
        playersWKs = new ArrayList<String>(Arrays.asList("playersWKsGW1", "playersWKsGW2", "playersWKsGW3"));
        playersAllRounders = new ArrayList<String>(Arrays.asList("playersAllRoundersGW1", "playersAllRoundersGW2", "playersAllRoundersGW3"));
        updateBatsmen = findViewById(R.id.updateBatsmenBtn);
        updateBowlers = findViewById(R.id.updateBowlersBtn);
        updateWK = findViewById(R.id.updateWKBtn);
        updateAR = findViewById(R.id.updateARBtn);
        nextGWBtn = findViewById(R.id.nextGWBtn);
        db = FirebaseFirestore.getInstance();

        db.collection("user").whereEqualTo("email", "admin@hotmail.com").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                gameweekNo = (String) documentSnapshot.get("gameweekNo");
            }
        });

        nextGWBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int x = Integer.parseInt(gameweekNo) + 1;
                gameweekNo = Integer.toString(x);
                db.collection("user").document("bC23QwohqghsECqq2w6T").update("gameweekNo",gameweekNo);
                //need to reset all player points to 0
                /*db.collection("players").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                String doc = (String) document.get("name");
                                if (doc != null){
                                    db.collection("players").document(doc).update("gwPoints", "0");
                                }
                            }
                        }
                    }
                });*/
            }
        });

        updateBatsmen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("players").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                //System.out.println(document.get("name"));
                                nameBat = (String) document.get("name");
                                updateBatsmenPoints(nameBat);
                            }
                        }
                    }
                });

            }
        });

        updateBowlers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("playersBowlers").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                nameBowl = (String) document.get("name");
                                updateBowlersPoints(nameBowl);
                            }
                        }
                    }
                });

            }
        });

        updateWK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("playersWKs").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                nameWK = (String) document.get("name");
                                System.out.println(nameWK);
                                updateWKsPoints(nameWK);
                            }
                        }
                    }
                });

            }
        });

        updateAR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("playersAllRounders").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                nameAR = (String) document.get("name");
                                System.out.println(nameAR);
                                updateARPoints(nameAR);
                            }
                        }
                    }
                });

            }
        });

    }

    private void updateBatsmenPoints(String name) {

        db.collection(players.get(Integer.parseInt(gameweekNo))).document(name).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                runs = ds.getString("runs");
                sixes = ds.getString("sixes");
                fours = ds.getString("fours");
                twos = ds.getString("twos");
                gwPointsBat = Integer.toString((Integer.parseInt(runs) * 2) + (Integer.parseInt(sixes) * 3) + (Integer.parseInt(fours) * 2) + (Integer.parseInt(twos)));
                db.collection("players").document(name).update("gwPoints",gwPointsBat);
            }
        });

    }

    private void updateBowlersPoints(String name){

        db.collection(playersBowlers.get(Integer.parseInt(gameweekNo))).document(name).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                wickets = ds.getString("wickets");
                maidens = ds.getString("maidens");
                wicket_maidens = ds.getString("wicket_maidens");
                gwPointsBowlers = Integer.toString((Integer.parseInt(wickets) * 2) + (Integer.parseInt(maidens)) + (Integer.parseInt(wicket_maidens) * 3));
                db.collection("playersBowlers").document(name).update("gwPoints",gwPointsBowlers);
            }
        });

    }

    private void updateWKsPoints(String name){

        db.collection(playersWKs.get(Integer.parseInt(gameweekNo))).document(name).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                System.out.println(name);
                catches = ds.getString("catches");
                stumpings = ds.getString("stumpings");
                runOuts = ds.getString("runOuts");
                played = ds.getString("played");
                gwPointsWK = Integer.toString((Integer.parseInt(catches) * 10) + (Integer.parseInt(stumpings) * 15) + (Integer.parseInt(runOuts) * 10) + Integer.parseInt(played));
                db.collection("playersWKs").document(name).update("gwPoints",gwPointsWK);
            }
        });

    }

    private void updateARPoints(String name){

        db.collection(playersAllRounders.get(Integer.parseInt(gameweekNo))).document(name).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                arRuns = ds.getString("runs");
                arWickets = ds.getString("wickets");
                arCatches = ds.getString("catches");
                gwPointsAR = Integer.toString((Integer.parseInt(arRuns) * 2) + (Integer.parseInt(arWickets) * 10) + (Integer.parseInt(arCatches)));
                db.collection("playersAllRounders").document(name).update("gwPoints",gwPointsAR);
            }
        });

    }

}