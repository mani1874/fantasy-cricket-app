package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//this class implements the transfer functionality. This allows users to trade players
public class TransfersPage extends AppCompatActivity {

    private TextView teamName;
    private TextView txtCost;
    private TextView txtBudget;
    private Button confirm;
    private Button freeHit;
    private ImageView refresh;
    private String batsmenSelected;
    private String bowlerSelected;
    private String wicketKeeperSelected;
    private String allRounderSelected;

    private ImageView bat1;
    private ImageView bat2;
    private ImageView bat3;
    private ImageView bat4;
    private ImageView bowl1;
    private ImageView bowl2;
    private ImageView bowl3;
    private ImageView wicketKeeper1;
    private ImageView ar1;
    private ImageView ar2;
    private ImageView ar3;

    private TextView txtBat1;
    private TextView txtBat2;
    private TextView txtBat3;
    private TextView txtBat4;
    private TextView txtBowl1;
    private TextView txtBowl2;
    private TextView txtBowl3;
    private TextView txtWicketKeeper;
    private TextView txtAR1;
    private TextView txtAR2;
    private TextView txtAR3;

    private String emailID;
    FirebaseFirestore db;
    private String price;
    private ArrayList<TextView> chosenPlayers;
    private String cost;
    private Boolean freeHitBool;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transfers_page);
        this.setTitle("Make transfers");
        teamName = findViewById(R.id.teamNameTV);
        txtCost = findViewById(R.id.costTV);
        txtBudget = findViewById(R.id.budgetTV);
        confirm = findViewById(R.id.confirmTransfersBtn);
        freeHit = findViewById(R.id.freeHitBtn);
        refresh = findViewById(R.id.refreshBtn);

        bat1 = findViewById(R.id.bat1);
        bat2 = findViewById(R.id.bat2);
        bat3 = findViewById(R.id.bat3);
        bat4 = findViewById(R.id.bat4);
        bowl1 = findViewById(R.id.bowl1);
        bowl2 = findViewById(R.id.bowl2);
        bowl3 = findViewById(R.id.bowl3);
        wicketKeeper1 = findViewById(R.id.wk1);
        ar1 = findViewById(R.id.ar1);
        ar2 = findViewById(R.id.ar2);
        ar3 = findViewById(R.id.ar3);

        txtBat1 = findViewById(R.id.txtBat1);
        txtBat2 = findViewById(R.id.txtBat2);
        txtBat3 = findViewById(R.id.txtBat3);
        txtBat4 = findViewById(R.id.txtBat4);
        txtBowl1 = findViewById(R.id.txtBowl1);
        txtBowl2 = findViewById(R.id.txtBowl2);
        txtBowl3 = findViewById(R.id.txtBowl3);
        txtWicketKeeper = findViewById(R.id.txtWK1);
        txtAR1 = findViewById(R.id.txtAR1);
        txtAR2 = findViewById(R.id.txtAR2);
        txtAR3 = findViewById(R.id.txtAR3);

        emailID = LoginActivity.getEmail();
        db = FirebaseFirestore.getInstance();
        chosenPlayers = new ArrayList<TextView>(Arrays.asList(txtBat1,txtBat2,txtBat3,txtBat4,txtBowl1,txtBowl2,txtBowl3,txtAR1,txtAR2,txtAR3,txtWicketKeeper));
        freeHitBool = false;

        //set cost in txtCost TV
        txtCost.setText(IntermediatePage.cost);

        //set budget in txtBudget
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                //IntermediatePage.budget = ds.getString("teamBudget");
                txtBudget.setText(ds.getString("teamBudget"));
                String tName = ds.getString("teamName");
                tName = "Transfers for " + tName;
                teamName.setText(tName);
            }
        });

        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //do validation of budget and duplicates
                //check whether free hit is selected or not
                //update overall points with cost
                //change intent
                if (Integer.parseInt(IntermediatePage.budget) < 0){
                    Toast.makeText(TransfersPage.this, "Insufficient funds to complete selection!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (containsDuplicates(chosenPlayers)){
                    Toast.makeText(TransfersPage.this, "You have selected the same player more than once!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!(freeHitBool)){
                    updatePointsAfterCost();
                }
                else{
                    updateFreeHitPlayed();
                }
                Intent startIntent = new Intent(TransfersPage.this, HomeActivity.class);
                startActivity(startIntent);
                finish();
            }
        });

        //allows users to refresh their transfers cost and remaining budget
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBudget.setText(IntermediatePage.budget);
                cost = calculateCost();
                System.out.println(cost);
                txtCost.setText(cost);
            }
        });

        //transfer cost is initiated at 0
        cost = "0";
        //grab the data of team from db
        setBatsmenData();
        setBowlerData();
        setWKandARData();

        //user selects to transfer a batsmen
        bat1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen1";
                updateBudgetBatsmen((txtBat1.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBatsmen.class); //they are taken to the screen where they can select a batsmen
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bat2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen2";
                updateBudgetBatsmen((txtBat2.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bat3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen3";
                updateBudgetBatsmen((txtBat3.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bat4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen4";
                updateBudgetBatsmen((txtBat4.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        //user selects to transfer a bowler
        bowl1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bowlerSelected = "bowler1";
                updateBudgetBowlers((txtBowl1.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBowlers.class); //they are taken to the screen where they can select a bowler
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bowl2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bowlerSelected = "bowler2";
                updateBudgetBowlers((txtBowl2.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBowlers.class);
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bowl3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bowlerSelected = "bowler3";
                updateBudgetBowlers((txtBowl3.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferBowlers.class);
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

        //user chooses to select a wicketkeeper
        wicketKeeper1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wicketKeeperSelected = "wicketKeeper";
                updateBudgetWicketKeepers((txtWicketKeeper.getText().toString()).replaceAll(" ","_"));
                Intent startIntent = new Intent(TransfersPage.this, TransferWK.class); //they are taken to the screen where they can select a wicketkeeper
                startIntent.putExtra("wicketKeeperSelected", wicketKeeperSelected);
                startActivity(startIntent);
                finish();
            }
        });

        //user chooses to select an all-rounder
        ar1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allRounderSelected = "allRounder1";
                updateBudgetAllRounders((txtAR1.getText().toString().replaceAll(" ","_")));
                Intent startIntent = new Intent(TransfersPage.this, TransferAllRounders.class); //they are taken to the screen where they can select an all-rounder
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

        ar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allRounderSelected = "allRounder2";
                updateBudgetAllRounders((txtAR2.getText().toString().replaceAll(" ","_")));
                Intent startIntent = new Intent(TransfersPage.this, TransferAllRounders.class);
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

        ar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allRounderSelected = "allRounder3";
                updateBudgetAllRounders((txtAR3.getText().toString().replaceAll(" ","_")));
                Intent startIntent = new Intent(TransfersPage.this, TransferAllRounders.class);
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

        //they can play a free hit chip
        freeHit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        DocumentSnapshot ds = task.getResult();
                        //validation to check they're eligible
                        if ((ds.getString("freeHitPlayed")).equals("2")){
                            Toast.makeText(TransfersPage.this, "Sorry you have already played 2 Free Hit chips!", Toast.LENGTH_SHORT).show();
                        }
                        else{
                            if (freeHitBool){
                                freeHit.setBackgroundColor(Color.rgb(98,0,238));
                                freeHitBool = false;
                            }
                            else{
                                freeHit.setBackgroundColor(Color.GREEN);
                                freeHitBool = true;
                            }
                        }
                    }
                });
            }
        });

    }

    private void setWKandARData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtWicketKeeper.setText((ds.getString("wicketKeeper")).replaceAll("_"," "));
                txtAR1.setText((ds.getString("allRounder1")).replaceAll("_"," "));
                txtAR2.setText((ds.getString("allRounder2")).replaceAll("_"," "));
                txtAR3.setText((ds.getString("allRounder3")).replaceAll("_"," "));
            }
        });
    }

    private void setBowlerData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBowl1.setText((ds.getString("bowler1")).replaceAll("_"," "));
                txtBowl2.setText((ds.getString("bowler2")).replaceAll("_"," "));
                txtBowl3.setText((ds.getString("bowler3")).replaceAll("_"," "));
            }
        });
    }

    private void setBatsmenData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBat1.setText((ds.getString("batsmen1")).replaceAll("_"," "));
                txtBat2.setText((ds.getString("batsmen2")).replaceAll("_"," "));
                txtBat3.setText((ds.getString("batsmen3")).replaceAll("_"," "));
                txtBat4.setText((ds.getString("batsmen4")).replaceAll("_"," "));
            }
        });
    }

    private void updateBudgetdb(){
        //update budget in db
        Map<String,Object> newBudget = new HashMap<>();
        newBudget.put("teamBudget",IntermediatePage.budget);
        db.collection("teams").document(emailID).update(newBudget);
    }

    //update budget after a batsmen has been transferred
    private void updateBudgetBatsmen(String playerName){
        db.collection("players").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                price = ds.getString("price");
                if (price != null) {
                    int numPrice = Integer.parseInt(price);
                    int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                    IntermediatePage.budget = Integer.toString(numBudget);
                    updateBudgetdb();
                }
            }
        });
    }

    //update budget after a bowler has been transferred
    private void updateBudgetBowlers(String playerName){
        db.collection("playersBowlers").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                price = ds.getString("price");
                if (price != null) {
                    int numPrice = Integer.parseInt(price);
                    int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                    IntermediatePage.budget = Integer.toString(numBudget);
                    updateBudgetdb();
                }
            }
        });
    }

    //update budget after a wicketkeeper has been transferred
    private void updateBudgetWicketKeepers(String playerName){
        db.collection("playersWKs").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                price = ds.getString("price");
                if (price != null) {
                    int numPrice = Integer.parseInt(price);
                    int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                    IntermediatePage.budget = Integer.toString(numBudget);
                    updateBudgetdb();
                }
            }
        });
    }

    //update budget after an all-rounder has been transferred
    private void updateBudgetAllRounders(String playerName){
        db.collection("playersAllRounders").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                price = ds.getString("price");
                if (price != null) {
                    int numPrice = Integer.parseInt(price);
                    int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                    IntermediatePage.budget = Integer.toString(numBudget);
                    updateBudgetdb();
                }
            }
        });
    }

    //calculate cost of transfers
    private String calculateCost(){

        //original team list from home activity
        //changed team list from this activity
        //combine lists and create set
        //check if set is same size as original team list
        //if size not the same then see the difference in length of lists and multiply by -4
        //return cost
        int transferNo = 0;
        int cost;
        ArrayList<String> strPlayers = new ArrayList<String>();
        strPlayers = createStringArray(chosenPlayers);
        strPlayers.addAll(HomeActivity.playersList);
        Set<String> setPlayers = new HashSet<String>(strPlayers);
        transferNo = setPlayers.size() - HomeActivity.playersList.size();
        cost = transferNo * -4;
        return Integer.toString(cost);
    }

    public ArrayList<String> createStringArray(ArrayList<TextView> players){
        ArrayList<String> strArray = new ArrayList<String>();
        for (int i=0; i< players.size(); i++){
            strArray.add(players.get(i).getText().toString());
        }
        return strArray;
    }

    private void updatePointsAfterCost(){

        db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                if ((ds.getString("overallPoints")) != null){
                    int numPoints = Integer.parseInt(ds.getString("overallPoints"));
                    int numCost = Integer.parseInt(cost);
                    //System.out.println("This will be your cost "+ numCost);
                    numPoints = numPoints + numCost;
                    Map<String,Object> newPoints = new HashMap<>();
                    newPoints.put("overallPoints", Integer.toString(numPoints));
                    db.collection("teams").document(emailID).update(newPoints);
                }
            }
        });

    }

    private void updateFreeHitPlayed(){

        db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                if ((ds.getString("freeHitPlayed")) != null){
                    int numFreeHitPlayed = Integer.parseInt((ds.getString("freeHitPlayed")));
                    numFreeHitPlayed = numFreeHitPlayed + 1;
                    Map<String,Object> newFHP = new HashMap<>();
                    newFHP.put("freeHitPlayed", Integer.toString(numFreeHitPlayed));
                    db.collection("teams").document(emailID).update(newFHP);
                }
            }
        });

    }

    public Boolean containsDuplicates(ArrayList<TextView> players){
        //create new string array
        //declare hashset using array
        //compare size of hashset and array to determine if there are any duplicates
        ArrayList<String> strPlayers = new ArrayList<String>();
        strPlayers = createStringArray(players);
        Set<String> setPlayers = new HashSet<String>(strPlayers);
        if (setPlayers.size() < strPlayers.size()){
            return true;
        }
        return false;
    }

}