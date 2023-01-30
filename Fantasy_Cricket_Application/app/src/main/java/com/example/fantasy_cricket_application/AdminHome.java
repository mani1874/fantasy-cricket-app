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
import java.util.HashMap;
import java.util.Map;

public class AdminHome extends AppCompatActivity {

    private Button updateBatsmen;
    private Button updateBowlers;
    private Button updateWK;
    private Button updateAR;
    private Button nextGWBtn;
    private Button updateTeamsButton;
    private Button updateGWPointsBtn;
    private Button updateOverallPoints;
    FirebaseFirestore db;
    ArrayList<String> players;
    ArrayList<String> playersBowlers;
    ArrayList<String> playersWKs;
    ArrayList<String> playersAllRounders;
    ArrayList<String> batsmen, bowlers, allRounders, wicketKeepers;
    ArrayList<Integer> arrBatPoints = new ArrayList<>();
    ArrayList<Integer> arrBowlPoints = new ArrayList<>();
    ArrayList<Integer> arrARPoints = new ArrayList<>();
    ArrayList<Integer> arrWKPoints = new ArrayList<>();
    private String runs, sixes, fours, twos;
    private String wickets, maidens, wicket_maidens;
    private String catches, stumpings, runOuts, played;
    private String arRuns, arWickets, arCatches;
    private String allRounder1, allRounder2, allRounder3, batsmen1, batsmen2, batsmen3, batsmen4, bowler1, bowler2, bowler3, wicketKeeper;
    private String arPoints, batPoints, bowlPoints, wkPoints;
    public int intBatPoints;
    public int intBowlPoints;
    private String gwPointsBat;
    private String gwPointsBowlers;
    private String gwPointsWK;
    private String gwPointsAR;
    private String nameBat;
    private String nameBowl;
    private String nameWK;
    private String nameAR;
    public String gameweekNo;
    public int numPoints = 0; //used for batsmen
    public int numBowlPoints = 0;
    public int numARPoints = 0;
    public int numWKPoints = 0;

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
        updateTeamsButton = findViewById(R.id.updateTeamsBtn);
        updateGWPointsBtn = findViewById(R.id.randomBtn1);
        updateOverallPoints = findViewById(R.id.updateOverallGWBtn);
        db = FirebaseFirestore.getInstance();

        db.collection("user").whereEqualTo("email", "admin@hotmail.com").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                gameweekNo = (String) documentSnapshot.get("gameweekNo");
            }
        });

        updateGWPointsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*System.out.println(arrBatPoints);
                System.out.println(arrBowlPoints);
                System.out.println(arrARPoints);
                System.out.println(arrWKPoints);
                System.out.println(arrBatPoints.get(0)+arrBowlPoints.get(0)+arrARPoints.get(0)+arrWKPoints.get(0));*/
                db.collection("teams").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            int i = 0;
                            for (QueryDocumentSnapshot document : task.getResult()){
                                try {
                                    Thread.sleep(500);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                String tName = (String) document.get("teamName");
                                String id = document.getId();
                                int pointsTally = 0;
                                if (tName.equals("admin123")){
                                    continue;
                                }
                                pointsTally = arrBatPoints.get(i)+arrBowlPoints.get(i)+arrARPoints.get(i)+arrWKPoints.get(i);
                                db.collection("teams").document(id).update("gwPoints",Integer.toString(pointsTally));
                                i++;
                            }
                        }
                    }
                });
            }
        });

        nextGWBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int x = Integer.parseInt(gameweekNo) + 1;
                gameweekNo = Integer.toString(x);
                db.collection("user").document("bC23QwohqghsECqq2w6T").update("gameweekNo",gameweekNo);
                //need to reset all chips
                resetChips();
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

        updateTeamsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.collection("teams").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                try {
                                    Thread.sleep(500);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                String teamName = (String) document.get("teamName");
                                if (teamName.equals("admin123")){
                                    continue;
                                }
                                allRounder1 = (String) document.get("allRounder1");
                                allRounder2 = (String) document.get("allRounder2");
                                allRounder3 = (String) document.get("allRounder3");
                                batsmen1 = (String) document.get("batsmen1");
                                batsmen2 = (String) document.get("batsmen2");
                                batsmen3 = (String) document.get("batsmen3");
                                batsmen4 = (String) document.get("batsmen4");
                                bowler1 = (String) document.get("bowler1");
                                bowler2 = (String) document.get("bowler2");
                                bowler3 = (String) document.get("bowler3");
                                wicketKeeper = (String) document.get("wicketKeeper");
                                allRounders = new ArrayList<String>(Arrays.asList(allRounder1, allRounder2, allRounder3));
                                batsmen = new ArrayList<String>(Arrays.asList(batsmen1, batsmen2, batsmen3, batsmen4));
                                bowlers = new ArrayList<String>(Arrays.asList(bowler1, bowler2, bowler3));
                                wicketKeepers = new ArrayList<String>(Arrays.asList(wicketKeeper));

                                //batPoints = CalculateBatPoints(batsmen);
                                try {
                                    numPoints = Integer.parseInt(CalculateBatPoints(batsmen));
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }

                                try{
                                    numBowlPoints = Integer.parseInt(CalculateBowlPoints(bowlers));
                                } catch (InterruptedException e){
                                    e.printStackTrace();
                                }

                                try{
                                    numARPoints = Integer.parseInt(CalculateARPoints(allRounders));
                                } catch (InterruptedException e){
                                    e.printStackTrace();
                                }
                                try{
                                    numWKPoints = Integer.parseInt(CalculateWKPoints(wicketKeepers));
                                } catch (InterruptedException e){
                                    e.printStackTrace();
                                }

                            }
                        }
                    }
                });
            }
        });

        updateOverallPoints.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.collection("teams").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                String tName = (String) document.get("teamName");
                                String id = document.getId();
                                if (tName.equals("admin123")){
                                    continue;
                                }
                                String gwPoints = (String) document.get("gwPoints");
                                String overallPoints = (String) document.get("overallPoints");
                                int tempPoints = Integer.parseInt(gwPoints) + Integer.parseInt(overallPoints);
                                db.collection("teams").document(id).update("overallPoints",Integer.toString(tempPoints));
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


    private String CalculateBatPoints(ArrayList<String> listBat) throws InterruptedException {
        //numPoints = 0;
        final int[] iBat = {0};
        for (int i=0;i<listBat.size();i++){
            Thread.sleep(500);
            System.out.println(listBat.get(i));
            db.collection("players").document(listBat.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iBat[0]++;
                    DocumentSnapshot ds = task.getResult();
                    numPoints = Integer.parseInt(ds.getString("gwPoints")) + numPoints;
                    System.out.println(ds.getString("gwPoints"));
                    if (iBat[0] ==4){
                        //System.out.println(numPoints);
                        arrBatPoints.add(numPoints);
                        numPoints = 0;
                    }
                }
            });
        }
        //System.out.println("numPoints is " + numPoints);
        return Integer.toString(numPoints);
    }

    private String CalculateBowlPoints(ArrayList<String> listBowl) throws InterruptedException {
        final int[] iBowl = {0};
        for(int i=0;i<listBowl.size();i++){
            Thread.sleep(500);
            db.collection("playersBowlers").document(listBowl.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iBowl[0]++;
                    DocumentSnapshot ds = task.getResult();
                    numBowlPoints = Integer.parseInt(ds.getString("gwPoints")) + numBowlPoints;
                    if (iBowl[0]==3){
                        arrBowlPoints.add(numBowlPoints);
                        numBowlPoints = 0;
                    }
                }
            });
        }

        return Integer.toString(numBowlPoints);
    }

    private String CalculateARPoints(ArrayList<String> listAR) throws InterruptedException {
        final int[] iAR = {0};
        for (int i=0;i<listAR.size();i++){
            Thread.sleep(500);
            db.collection("playersAllRounders").document(listAR.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iAR[0]++;
                    DocumentSnapshot ds = task.getResult();
                    numARPoints = Integer.parseInt(ds.getString("gwPoints")) + numARPoints;
                    if (iAR[0]==3){
                        arrARPoints.add(numARPoints);
                        numARPoints = 0;
                    }
                }
            });
        }
        return Integer.toString(numARPoints);
    }

    private String CalculateWKPoints(ArrayList<String> listWK) throws InterruptedException {
        final int[] iWK = {0};
        for (int i=0;i<listWK.size();i++){
            Thread.sleep(500);
            db.collection("playersWKs").document(listWK.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iWK[0]++;
                    DocumentSnapshot ds = task.getResult();
                    numWKPoints = Integer.parseInt(ds.getString("gwPoints")) + numWKPoints;
                    if (iWK[0]==1){
                        arrWKPoints.add(numWKPoints);
                        numWKPoints = 0;
                    }
                }
            });
        }
        return Integer.toString(numWKPoints);
    }

    private void resetChips(){
        //set double points to false
        //set triple captain to false
        db.collection("teams").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()){
                    for (QueryDocumentSnapshot document : task.getResult()){
                        String id = document.getId();
                        Map<String,Object> resetChips = new HashMap<>();
                        resetChips.put("tripleCaptain","false");
                        resetChips.put("doublePoints","false");
                        db.collection("teams").document(id).update(resetChips);
                    }
                }
            }
        });
    }

}