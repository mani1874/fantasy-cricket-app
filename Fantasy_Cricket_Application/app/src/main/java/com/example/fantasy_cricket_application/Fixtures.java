package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Fixtures extends AppCompatActivity {

    private TextView team1;
    private Button fixtureBack;
    private Button fixtureList;
    private TextView barntGreenFix;
    private TextView halesowenFix;
    private TextView kidderministerFix;
    private TextView moseleyFix;
    private TextView ombersleyFix;
    private TextView shrewsburyFix;
    private TextView smethwickFix;
    private TextView wolverhamptonFix;

    private TextView bgPremiumTV;
    private TextView halesowenPremiumTV;
    private TextView kidderministerPremiumTV;
    private TextView moseleyPremiumTV;
    private TextView ombersleyPremiumTV;
    private TextView shrewsburyPremiumTV;
    private TextView smethwickPremiumTV;
    private TextView wolverhamptonPremiumTV;

    FirebaseFirestore db;
    ArrayList<String> fixNo = new ArrayList<>(Arrays.asList("fixture1","fixture2","fixture3"));
    List<String> topPlayerPicks;
    ArrayList<TextView> teamFixtures;
    ArrayList<TextView> teamPremiums;
    ArrayList<String> teams = new ArrayList<>(Arrays.asList("Barnt_Green","Halesowen","Kidderminister","Moseley","Ombersley","Shrewsbury","Smethwick","Wolverhampton"));
    ArrayList<String> teamPremPlayers = new ArrayList<>(Arrays.asList("Josh Banton","Eddie Rhodes","Matt Pardoe","Abraash Khan","Daryl Mitchell","Will Parton","Bilal Shafayat","Kieron Patel"));
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fixtures);
        this.setTitle("Fixture difficulty");

        team1 = findViewById(R.id.fixTVName);
        fixtureBack = findViewById(R.id.fixtureBack);
        fixtureList = findViewById(R.id.fixtureList);
        barntGreenFix = findViewById(R.id.barntGreenFixTV);
        halesowenFix = findViewById(R.id.halesowenFixTV);
        kidderministerFix = findViewById(R.id.kidderministerFixTV);
        moseleyFix = findViewById(R.id.moseleyFixTV);
        ombersleyFix = findViewById(R.id.ombersleyFixTV);
        shrewsburyFix = findViewById(R.id.shrewsburyFixTV);
        smethwickFix = findViewById(R.id.smethwickFixTV);
        wolverhamptonFix = findViewById(R.id.wolverhamptonFixTV);
        topPlayerPicks = new ArrayList<>();
        bgPremiumTV = findViewById(R.id.bgPremiumTV);
        halesowenPremiumTV = findViewById(R.id.halesowenPremiumTV);
        kidderministerPremiumTV = findViewById(R.id.kidderministerPremiumTV);
        moseleyPremiumTV = findViewById(R.id.moseleyPremiumTV);
        ombersleyPremiumTV = findViewById(R.id.ombersleyPremiumTV);
        shrewsburyPremiumTV = findViewById(R.id.shrewsburyPremiumTV);
        smethwickPremiumTV = findViewById(R.id.smethwickPremiumTV);
        wolverhamptonPremiumTV = findViewById(R.id.wolverhamptonPremiumTV);
        db = FirebaseFirestore.getInstance();

        teamFixtures = new ArrayList<>(Arrays.asList(barntGreenFix,halesowenFix,kidderministerFix,moseleyFix,ombersleyFix,shrewsburyFix,smethwickFix,wolverhamptonFix));
        teamPremiums = new ArrayList<>(Arrays.asList(bgPremiumTV,halesowenPremiumTV,kidderministerPremiumTV,moseleyPremiumTV,ombersleyPremiumTV,shrewsburyPremiumTV,smethwickPremiumTV,wolverhamptonPremiumTV));

        db.collection("fixtures").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()){
                    int i = 0;
                    for (QueryDocumentSnapshot document : task.getResult()){
                        String fix = (String) document.get(fixNo.get(Integer.parseInt(HomeActivity.gwNo)));
                        long results = 0;
                        if ((Integer.parseInt(HomeActivity.gwNo) == 0)){
                            results = (long) document.get("w1Result") + (long) document.get("w2Result");
                        }
                        else if ((Integer.parseInt(HomeActivity.gwNo) == 1)){
                            results = (long) document.get("w2Result") + (long) document.get("w3Result");
                        }
                        else{
                            results = (long) document.get("w3Result") + (long) document.get("w4Result");
                        }

                        String premium = (String) document.get("premiumPlayer");

                        if ((results == 4)||(results == 3)){
                            teamFixtures.get(teams.indexOf(fix)).setBackgroundColor(Color.parseColor("#D92121"));
                            teamFixtures.get(i).setText(fix);
                            teamPremiums.get(i).setText(premium);
                            i++;
                        }
                        else if (results == 2){
                            teamFixtures.get(teams.indexOf(fix)).setBackgroundColor(Color.parseColor("#808080"));
                            teamFixtures.get(i).setText(fix);
                            teamPremiums.get(i).setText(premium);
                            topPlayerPicks.add(teamPremPlayers.get(teams.indexOf(fix)));
                            i++;
                        }

                        else{
                            teamFixtures.get(teams.indexOf(fix)).setBackgroundColor(Color.parseColor("#0F9D58"));
                            teamFixtures.get(i).setText(fix);
                            teamPremiums.get(i).setText(premium);
                            topPlayerPicks.add(teamPremPlayers.get(teams.indexOf(fix)));
                            i++;
                        }

                    }

                }
            }
        });

        fixtureBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Fixtures.this, HomeActivity.class));
                finish();
            }
        });

        team1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //team1.setBackgroundColor(Color.parseColor("#0F9D58"));

            }
        });

        fixtureList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialogBox();
            }
        });

    }

    private void ShowDialogBox(){
        Dialog dialog = new Dialog(Fixtures.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.fixturedialog);

        TextView topPicks = dialog.findViewById(R.id.picks);
        topPicks.setText(String.join(", ", topPlayerPicks));//random comment

        dialog.show();
    }

}