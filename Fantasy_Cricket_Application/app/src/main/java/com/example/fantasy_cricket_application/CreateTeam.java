package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CreateTeam extends AppCompatActivity {

    private String emailID;
    private String batsmenSelected;
    private String bowlerSelected;
    private String allRounderSelected;
    private String wicketKeeperSelected;
    FirebaseFirestore db;

    private ImageView batsmen1;
    private ImageView batsmen2;
    private ImageView batsmen3;
    private ImageView batsmen4;

    private ImageView bowler1;
    private ImageView bowler2;
    private ImageView bowler3;

    private ImageView wicketKeeper;
    private ImageView allRounder1;
    private ImageView allRounder2;
    private ImageView allRounder3;

    private TextView txtBatsmen1;
    private TextView txtBatsmen2;
    private TextView txtBatsmen3;
    private TextView txtBatsmen4;

    private TextView txtBowler1;
    private TextView txtBowler2;
    private TextView txtBowler3;

    private TextView txtWicketKeeper;
    private TextView txtAllRounder1;
    private TextView txtAllRounder2;
    private TextView txtAllRounder3;
    private ArrayList<TextView> chosenPlayers; //= new ArrayList<TextView>(Arrays.asList(txtBatsmen1, txtBatsmen2, txtBatsmen3, txtBatsmen4, txtBowler1, txtBowler2, txtBowler3, txtAllRounder1, txtAllRounder2, txtAllRounder3, txtWicketKeeper));

    private TextView txtBudget;
    //private EditText txtName;
    private String price;
    private ImageButton refresh;
    private Button confirmTeam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_team);
        this.setTitle("Create team");
        emailID = RegisterActivity.getEmailID();
        db = FirebaseFirestore.getInstance();

        batsmen1 = findViewById(R.id.batsmen1);
        batsmen2 = findViewById(R.id.batsmen2);
        batsmen3 = findViewById(R.id.batsmen3);
        batsmen4 = findViewById(R.id.batsmen4);

        bowler1 = findViewById(R.id.bowler1);
        bowler2 = findViewById(R.id.bowler2);
        bowler3 = findViewById(R.id.bowler3);

        wicketKeeper = findViewById(R.id.wicketKeeper);
        allRounder1 = findViewById(R.id.allRounder1);
        allRounder2 = findViewById(R.id.allRounder2);
        allRounder3 = findViewById(R.id.allRounder3);

        txtBatsmen1 = findViewById(R.id.txtBatsmen1);
        txtBatsmen2 = findViewById(R.id.txtBatsmen2);
        txtBatsmen3 = findViewById(R.id.txtBatsmen3);
        txtBatsmen4 = findViewById(R.id.txtBatsmen4);

        txtBowler1 = findViewById(R.id.txtBowler1);
        txtBowler2 = findViewById(R.id.txtBowler2);
        txtBowler3 = findViewById(R.id.txtBowler3);

        txtWicketKeeper = findViewById(R.id.txtWicketKeeper);
        txtAllRounder1 = findViewById(R.id.txtAllrounder1);
        txtAllRounder2 = findViewById(R.id.txtAllrounder2);
        txtAllRounder3 = findViewById(R.id.txtAllrounder3);
        //chosenPlayers = new ArrayList<String>(Arrays.asList(txtBatsmen1.getText().toString(), txtBatsmen2.getText().toString(), txtBatsmen3.getText().toString(), txtBatsmen4.getText().toString(), txtBowler1.getText().toString(), txtBowler2.getText().toString(), txtBowler3.getText().toString(), txtAllRounder1.getText().toString(), txtAllRounder2.getText().toString(), txtAllRounder3.getText().toString(), txtWicketKeeper.getText().toString()));

        txtBudget = findViewById(R.id.txtBudget);
        //txtName = findViewById(R.id.editTxtTeamName);
        confirmTeam = findViewById(R.id.confirmTeam);
        refresh = findViewById(R.id.refreshBudget);

        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBudget.setText(ds.getString("teamBudget"));
                //txtBudget.invalidate();
                //txtBudget.requestLayout();
            }
        });

        //setUpdatedBudget();
        setBatsmenData();
        setBowlerData();
        setWKandAllRounderData();
        chosenPlayers = new ArrayList<TextView>(Arrays.asList(txtBatsmen1, txtBatsmen2, txtBatsmen3, txtBatsmen4, txtBowler1, txtBowler2, txtBowler3, txtAllRounder1, txtAllRounder2, txtAllRounder3, txtWicketKeeper));


        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBudget.setText(IntermediatePage.budget);
            }
        });

        confirmTeam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //need to check the whole team has been selected
                if (containsEmptyPlayer(chosenPlayers)){
                    Toast.makeText(CreateTeam.this, "Not all players have been selected!", Toast.LENGTH_SHORT).show();
                    return;
                }
                //need to check the budget has been maintained >=0
                if (Integer.parseInt(IntermediatePage.budget) < 0) {
                    Toast.makeText(CreateTeam.this, "Insufficient funds to complete selection!", Toast.LENGTH_SHORT).show();
                    return;
                }
                //need to check the team name has been entered
                //if (txtName.getText().toString().isEmpty()){
                //    Toast.makeText(CreateTeam.this, "Please enter a team name", Toast.LENGTH_SHORT).show();
                //    return;
                //}
                //need to check there are no duplicate players chosen
                if (containsDuplicates(chosenPlayers)){
                    Toast.makeText(CreateTeam.this, "You have selected the same player more than once!", Toast.LENGTH_SHORT).show();
                    return;
                }
                //If all this passes, change the intent to home page, team name need adding?
                //System.out.println(containsEmptyPlayer(chosenPlayers));
                Intent startIntent = new Intent(CreateTeam.this, LoginActivity.class);
                startActivity(startIntent);
                finish();
            }

        });



        batsmen1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen1";
                updateBudgetBatsmen(txtBatsmen1.getText().toString().replaceAll(" ","_"));
                //Toast.makeText(CreateTeam.this, "this button works", Toast.LENGTH_SHORT).show();
                Intent startIntent = new Intent(CreateTeam.this, SelectBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        batsmen2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen2";
                updateBudgetBatsmen(txtBatsmen2.getText().toString().replaceAll(" ","_"));
                //Toast.makeText(CreateTeam.this, "this button works", Toast.LENGTH_SHORT).show();
                Intent startIntent = new Intent(CreateTeam.this, SelectBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        batsmen3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen3";
                updateBudgetBatsmen(txtBatsmen3.getText().toString().replaceAll(" ","_"));
                //Toast.makeText(CreateTeam.this, "this button works", Toast.LENGTH_SHORT).show();
                Intent startIntent = new Intent(CreateTeam.this, SelectBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        batsmen4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                batsmenSelected = "batsmen4";
                updateBudgetBatsmen(txtBatsmen4.getText().toString().replaceAll(" ","_"));
                //Toast.makeText(CreateTeam.this, "this button works", Toast.LENGTH_SHORT).show();
                Intent startIntent = new Intent(CreateTeam.this, SelectBatsmen.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bowler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bowlerSelected = "bowler1";
                updateBudgetBowlers(txtBowler1.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectBowlers.class);
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bowler2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bowlerSelected = "bowler2";
                updateBudgetBowlers(txtBowler2.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectBowlers.class);
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

        bowler3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bowlerSelected = "bowler3";
                updateBudgetBowlers(txtBowler3.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectBowlers.class);
                startIntent.putExtra("bowlerSelected", bowlerSelected);
                startActivity(startIntent);
                finish();
            }
        });

        allRounder1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allRounderSelected = "allRounder1";
                updateBudgetAllRounders(txtAllRounder1.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectAllRounders.class);
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

        allRounder2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allRounderSelected = "allRounder2";
                updateBudgetAllRounders(txtAllRounder2.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectAllRounders.class);
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

        allRounder3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allRounderSelected = "allRounder3";
                updateBudgetAllRounders(txtAllRounder3.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectAllRounders.class);
                startIntent.putExtra("allRounderSelected", allRounderSelected);
                startActivity(startIntent);
                finish();
            }
        });

        wicketKeeper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wicketKeeperSelected = "wicketKeeper";
                updateBudgetWicketKeepers(txtWicketKeeper.getText().toString().replaceAll(" ","_"));
                Intent startIntent = new Intent(CreateTeam.this, SelectWK.class);
                startIntent.putExtra("wicketKeeperSelected", wicketKeeperSelected);
                startActivity(startIntent);
                finish();
            }
        });
    }

    private void updateBudgetdb(){
        //update budget in db
        Map<String,Object> newBudget = new HashMap<>();
        newBudget.put("teamBudget",IntermediatePage.budget);
        db.collection("teams").document(emailID).update(newBudget);
    }

    private void updateBudgetBatsmen(String playerName) {
        if (playerName.equals("select")){
           return;
        }
        //get price of player, update budget variable
        else{
            db.collection("players").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    price = ds.getString("price");
                    if (price != null) {
                        int numPrice = Integer.parseInt(price);
                        int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                        System.out.println(IntermediatePage.budget);
                        IntermediatePage.budget = Integer.toString(numBudget);
                        System.out.println(numPrice);
                        System.out.println(IntermediatePage.budget);

                        updateBudgetdb();
                    }
                }
            });
        }
    }

    private void updateBudgetBowlers(String playerName) {
        if (playerName.equals("select")){
            return;
        }
        //get price of player, update budget variable
        else{
            db.collection("playersBowlers").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    price = ds.getString("price");
                    if (price != null) {
                        int numPrice = Integer.parseInt(price);
                        int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                        System.out.println(IntermediatePage.budget);
                        IntermediatePage.budget = Integer.toString(numBudget);
                        System.out.println(numPrice);
                        System.out.println(IntermediatePage.budget);

                        updateBudgetdb();
                    }
                }
            });
        }
    }

    private void updateBudgetAllRounders(String playerName) {
        if (playerName.equals("select")){
            return;
        }
        //get price of player, update budget variable
        else{
            db.collection("playersAllRounders").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    price = ds.getString("price");
                    if (price != null) {
                        int numPrice = Integer.parseInt(price);
                        int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                        System.out.println(IntermediatePage.budget);
                        IntermediatePage.budget = Integer.toString(numBudget);
                        System.out.println(numPrice);
                        System.out.println(IntermediatePage.budget);

                        updateBudgetdb();
                    }
                }
            });
        }
    }

    private void updateBudgetWicketKeepers(String playerName) {
        if (playerName.equals("select")){
            return;
        }
        //get price of player, update budget variable
        else{
            db.collection("playersWKs").document(playerName).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    price = ds.getString("price");
                    if (price != null) {
                        int numPrice = Integer.parseInt(price);
                        int numBudget = Integer.parseInt(IntermediatePage.budget) + numPrice;
                        System.out.println(IntermediatePage.budget);
                        IntermediatePage.budget = Integer.toString(numBudget);
                        System.out.println(numPrice);
                        System.out.println(IntermediatePage.budget);

                        updateBudgetdb();
                    }
                }
            });
        }
    }

    private void setUpdatedBudget(){
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBudget.setText(ds.getString("teamBudget"));
                txtBudget.invalidate();
                txtBudget.requestLayout();
            }
        });
    }


    private void setBatsmenData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBatsmen1.setText((ds.getString("batsmen1")).replaceAll("_"," "));
                txtBatsmen2.setText((ds.getString("batsmen2")).replaceAll("_"," "));
                txtBatsmen3.setText((ds.getString("batsmen3")).replaceAll("_"," "));
                txtBatsmen4.setText((ds.getString("batsmen4")).replaceAll("_"," "));
            }
        });
    }

    private void setBowlerData(){

        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBowler1.setText((ds.getString("bowler1")).replaceAll("_"," "));
                txtBowler2.setText((ds.getString("bowler2")).replaceAll("_"," "));
                txtBowler3.setText((ds.getString("bowler3")).replaceAll("_"," "));
            }
        });
    }

    private void setWKandAllRounderData(){
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtWicketKeeper.setText((ds.getString("wicketKeeper")).replaceAll("_"," "));
                txtAllRounder1.setText((ds.getString("allRounder1")).replaceAll("_"," "));
                txtAllRounder2.setText((ds.getString("allRounder2")).replaceAll("_"," "));
                txtAllRounder3.setText((ds.getString("allRounder3")).replaceAll("_"," "));
            }
        });
    }

    public Boolean containsEmptyPlayer(ArrayList<TextView> players){
        for (int i = 0; i < players.size(); i++){
            if (players.get(i).getText().toString().equals("select")){
                return true;
            }
        }
        return false;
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

    public ArrayList<String> createStringArray(ArrayList<TextView> players){
        ArrayList<String> strArray = new ArrayList<String>();
        for (int i=0; i< players.size(); i++){
            strArray.add(players.get(i).getText().toString());
        }
        return strArray;
    }

}