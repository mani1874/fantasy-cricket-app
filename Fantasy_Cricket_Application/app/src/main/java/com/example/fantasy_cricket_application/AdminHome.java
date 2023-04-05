package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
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

//This class is where all admin functionality has been implemented
public class AdminHome extends AppCompatActivity {

    //declaring all variables used in this screen
    private Button updateBatsmen;
    private Button updateBowlers;
    private Button updateWK;
    private Button updateAR;
    private Button nextGWBtn;
    private Button updateTeamsButton;
    private Button updateGWPointsBtn;
    private Button updateOverallPoints;
    private Button adminLogOut;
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
    private String tcBool, captainName;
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
        this.setTitle("Admin Home");
        players = new ArrayList<String>(Arrays.asList("playersGW1", "playersGW2", "playersGW3"));
        playersBowlers = new ArrayList<String>(Arrays.asList("playersBowlersGW1", "playersBowlersGW2", "playersBowlersGW3"));
        playersWKs = new ArrayList<String>(Arrays.asList("playersWKsGW1", "playersWKsGW2", "playersWKsGW3"));
        playersAllRounders = new ArrayList<String>(Arrays.asList("playersAllRoundersGW1", "playersAllRoundersGW2", "playersAllRoundersGW3"));
        updateBatsmen = findViewById(R.id.updateBatsmenBtn);
        updateBowlers = findViewById(R.id.updateBowlersBtn);
        updateWK = findViewById(R.id.updateWKBtn);
        updateAR = findViewById(R.id.updateARBtn);
        nextGWBtn = findViewById(R.id.nextGWBtn);
        adminLogOut = findViewById(R.id.adminLogOutBtn);
        updateTeamsButton = findViewById(R.id.updateTeamsBtn);
        updateGWPointsBtn = findViewById(R.id.randomBtn1);
        updateOverallPoints = findViewById(R.id.updateOverallGWBtn);
        db = FirebaseFirestore.getInstance(); //the Cloud Firestore database

        db.collection("user").whereEqualTo("email", "admin@hotmail.com").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                gameweekNo = (String) documentSnapshot.get("gameweekNo"); //grabbing the current gameweek number
            }
        });

        adminLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(AdminHome.this, "Logged out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(AdminHome.this, MainActivity.class));
                finish();
            }
        });

        updateGWPointsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Iterates through each user and updates their gw points tally that's already been calculated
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

        //Officially ends the admin updating process, gameweek number is updated. Chips are deactivated etc
        nextGWBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int x = Integer.parseInt(gameweekNo) + 1;
                gameweekNo = Integer.toString(x);
                db.collection("user").document("bC23QwohqghsECqq2w6T").update("gameweekNo",gameweekNo);
                resetChips();
                CalculateGWAverage(); //average gameweek points of all users is calculated
                UpdateFinished(); //Users can now access system functionality again as update is over
            }
        });

        //grabs all batsmen in order to work out their gameweek points tally
        updateBatsmen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("players").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                nameBat = (String) document.get("name");
                                updateBatsmenPoints(nameBat);
                            }
                        }
                    }
                });
                UpdateStarted(); //Users cannot access system functionality once update starts
            }
        });

        //grabs all bowlers in order to work out their gameweek points tally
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

        //grabs all wicketkeepers in order to work out their gameweek points tally
        updateWK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("playersWKs").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                nameWK = (String) document.get("name");
                                updateWKsPoints(nameWK);
                            }
                        }
                    }
                });

            }
        });

        //grabs all allrounders in order to work out their gameweek points tally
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

        //Iterates through each user's team and calculates their points scored for the GW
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
                                tcBool = (String) document.get("tripleCaptain");
                                captainName = (String) document.get("captainName");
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


                                try {
                                    numPoints = Integer.parseInt(CalculateBatPoints(batsmen,captainName,tcBool));
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }

                                try{
                                    numBowlPoints = Integer.parseInt(CalculateBowlPoints(bowlers,captainName,tcBool));
                                } catch (InterruptedException e){
                                    e.printStackTrace();
                                }

                                try{
                                    numARPoints = Integer.parseInt(CalculateARPoints(allRounders,captainName,tcBool));
                                } catch (InterruptedException e){
                                    e.printStackTrace();
                                }
                                try{
                                    numWKPoints = Integer.parseInt(CalculateWKPoints(wicketKeepers,captainName,tcBool));
                                } catch (InterruptedException e){
                                    e.printStackTrace();
                                }

                            }
                        }
                    }
                });
            }
        });

        //Updates each user's overall points tally and considers any chips in play
        updateOverallPoints.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.collection("teams").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                int tempPoints = 0;
                                String tName = (String) document.get("teamName");
                                String id = document.getId();
                                if (tName.equals("admin123")){
                                    continue;
                                }
                                String gwPoints = (String) document.get("gwPoints");
                                String overallPoints = (String) document.get("overallPoints");
                                String doubleP = (String) document.get("doublePoints");
                                if (doubleP.equals("true")){
                                    tempPoints = (Integer.parseInt(gwPoints)*2) + Integer.parseInt(overallPoints);
                                }
                                else{
                                    tempPoints = Integer.parseInt(gwPoints) + Integer.parseInt(overallPoints);
                                }
                                db.collection("teams").document(id).update("overallPoints",Integer.toString(tempPoints));
                            }
                        }
                    }
                });
            }
        });

    }

    //updates batsmens' points based on their real-life stats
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
                Map<String,Object> updateBat = new HashMap<>();
                updateBat.put("gwPoints",gwPointsBat);
                updateBat.put("numPoints",Integer.parseInt(gwPointsBat));
                db.collection("players").document(name).update(updateBat);
            }
        });

    }

    //updates bowlers' points based on their real-life stats
    private void updateBowlersPoints(String name){

        db.collection(playersBowlers.get(Integer.parseInt(gameweekNo))).document(name).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                wickets = ds.getString("wickets");
                maidens = ds.getString("maidens");
                wicket_maidens = ds.getString("wicket_maidens");
                gwPointsBowlers = Integer.toString((Integer.parseInt(wickets) * 2) + (Integer.parseInt(maidens)) + (Integer.parseInt(wicket_maidens) * 3));
                Map<String,Object> updateBowl = new HashMap<>();
                updateBowl.put("gwPoints",gwPointsBowlers);
                updateBowl.put("numPoints",Integer.parseInt(gwPointsBowlers));
                db.collection("playersBowlers").document(name).update(updateBowl);
            }
        });

    }

    //updates wicketkeepers' points based on their real-life stats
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
                gwPointsWK = Integer.toString((Integer.parseInt(catches) * 5) + (Integer.parseInt(stumpings) * 15) + (Integer.parseInt(runOuts) * 10) + Integer.parseInt(played));
                Map<String,Object> updateWK = new HashMap<>();
                updateWK.put("gwPoints",gwPointsWK);
                updateWK.put("numPoints",Integer.parseInt(gwPointsWK));
                db.collection("playersWKs").document(name).update(updateWK);
            }
        });

    }

    //updates all-rounders' points based on their real-life stats
    private void updateARPoints(String name){

        db.collection(playersAllRounders.get(Integer.parseInt(gameweekNo))).document(name).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                arRuns = ds.getString("runs");
                arWickets = ds.getString("wickets");
                arCatches = ds.getString("catches");
                gwPointsAR = Integer.toString((Integer.parseInt(arRuns) * 3) + (Integer.parseInt(arWickets) * 3) + (Integer.parseInt(arCatches)));
                Map<String,Object> updateAR = new HashMap<>();
                updateAR.put("gwPoints",gwPointsAR);
                updateAR.put("numPoints",Integer.parseInt(gwPointsAR));
                db.collection("playersAllRounders").document(name).update(updateAR);
            }
        });

    }

    //updates the points scored by each user's selected batsmen
    private String CalculateBatPoints(ArrayList<String> listBat, String capName, String tripCBool) throws InterruptedException {
        final int[] iBat = {0};
        for (int i=0;i<listBat.size();i++){
            Thread.sleep(500);
            System.out.println(listBat.get(i));
            db.collection("players").document(listBat.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iBat[0]++;
                    DocumentSnapshot ds = task.getResult();
                    if ((listBat.get(iBat[0]-1).equals(capName)) && ((tripCBool).equals("true"))){
                        numPoints = (Integer.parseInt(ds.getString("gwPoints"))*3) + numPoints;
                    }
                    else{
                        numPoints = Integer.parseInt(ds.getString("gwPoints")) + numPoints;
                    }
                    System.out.println(ds.getString("gwPoints"));
                    if (iBat[0] ==4){
                        arrBatPoints.add(numPoints);
                        numPoints = 0;
                    }
                }
            });
        }

        return Integer.toString(numPoints);
    }

    //updates the points scored by each user's selected bowlers
    private String CalculateBowlPoints(ArrayList<String> listBowl, String capName, String tripCBool) throws InterruptedException {
        final int[] iBowl = {0};
        for(int i=0;i<listBowl.size();i++){
            Thread.sleep(500);
            db.collection("playersBowlers").document(listBowl.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iBowl[0]++;
                    DocumentSnapshot ds = task.getResult();
                    if ((listBowl.get(iBowl[0]-1)).equals(capName) && (tripCBool.equals("true"))){
                        numBowlPoints = (Integer.parseInt(ds.getString("gwPoints"))*3) + numBowlPoints;
                    }
                    else{
                        numBowlPoints = Integer.parseInt(ds.getString("gwPoints")) + numBowlPoints;
                    }
                    if (iBowl[0]==3){
                        arrBowlPoints.add(numBowlPoints);
                        numBowlPoints = 0;
                    }
                }
            });
        }

        return Integer.toString(numBowlPoints);
    }

    //updates the points scored by each user's selected all-rounders
    private String CalculateARPoints(ArrayList<String> listAR, String capName, String tripCBool) throws InterruptedException {
        final int[] iAR = {0};
        for (int i=0;i<listAR.size();i++){
            Thread.sleep(500);
            db.collection("playersAllRounders").document(listAR.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iAR[0]++;
                    DocumentSnapshot ds = task.getResult();
                    if ((listAR.get(iAR[0]-1).equals(capName)) && (tripCBool.equals("true"))){
                        numARPoints = (Integer.parseInt(ds.getString("gwPoints"))*3) + numARPoints;
                    }
                    else{
                        numARPoints = Integer.parseInt(ds.getString("gwPoints")) + numARPoints;
                    }
                    if (iAR[0]==3){
                        arrARPoints.add(numARPoints);
                        numARPoints = 0;
                    }
                }
            });
        }
        return Integer.toString(numARPoints);
    }

    //updates the points scored by each user's selected wicketkeepers
    private String CalculateWKPoints(ArrayList<String> listWK, String capName, String tripCBool) throws InterruptedException {
        final int[] iWK = {0};
        for (int i=0;i<listWK.size();i++){
            Thread.sleep(500);
            db.collection("playersWKs").document(listWK.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    iWK[0]++;
                    DocumentSnapshot ds = task.getResult();
                    if ((listWK.get(iWK[0]-1).equals(capName)) && (tripCBool.equals("true"))){
                        numWKPoints = (Integer.parseInt(ds.getString("gwPoints"))*3) + numWKPoints;
                    }
                    else{
                        numWKPoints = Integer.parseInt(ds.getString("gwPoints")) + numWKPoints;
                    }

                    if (iWK[0]==1){
                        arrWKPoints.add(numWKPoints);
                        numWKPoints = 0;
                    }
                }
            });
        }
        return Integer.toString(numWKPoints);
    }

    //deactivates the chips for the new gameweek
    private void resetChips(){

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

    //average GW points across userbase calculated
    private void CalculateGWAverage(){
        final int[] points = {0};
        final int[] count = {0};
        db.collection("teams").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {

                if (task.isSuccessful()){
                    for (QueryDocumentSnapshot document : task.getResult()){
                        if (document.get("gwPoints") != null){
                            points[0] = Integer.parseInt((String) document.get("gwPoints")) + points[0];
                            count[0]++;
                        }
                    }
                    Average(points[0], count[0]);
                }
            }
        });
    }

    private void Average(int point, int i) {
        db.collection("user").document("bC23QwohqghsECqq2w6T").update("gwAverage",Integer.toString(point/(i-1)));
    }

    private void UpdateStarted(){
        db.collection("user").document("bC23QwohqghsECqq2w6T").update("update","true");
    }

    private void UpdateFinished(){
        db.collection("user").document("bC23QwohqghsECqq2w6T").update("update","false");
    }

}