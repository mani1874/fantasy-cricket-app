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

import org.checkerframework.checker.units.qual.A;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//This class is used to work out the fixture difficulty ratings for each club. It is also where recommendations are calculated
public class Fixtures extends AppCompatActivity {

    private TextView team1;
    private Button fixtureBack;
    private Button fixtureList;
    private Button fixtureTester;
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
    ArrayList<String> teamPremPlayers = new ArrayList<>(Arrays.asList("josh banton","eddie rhodes","matt pardoe","abraash khan","daryl mitchell","will parton","bilal shafayat","kieron patel"));
    ArrayList<String> inFormTeams;
    ArrayList<String> halesowenPlayers, barntGreenPlayers, moseleyPlayers, kidderministerPlayers, ombersleyPlayers, shrewsburyPlayers, smethwickPlayers, wolverhamptonPlayers;
    ArrayList<String> picks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fixtures);
        this.setTitle("Fixture difficulty");

        team1 = findViewById(R.id.fixTVName);
        fixtureBack = findViewById(R.id.fixtureBack);
        fixtureList = findViewById(R.id.fixtureList);
        fixtureTester = findViewById(R.id.testerBtn);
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
        inFormTeams = new ArrayList<String>();
        halesowenPlayers = new ArrayList<String>();
        barntGreenPlayers = new ArrayList<String>();
        moseleyPlayers = new ArrayList<String>();
        kidderministerPlayers = new ArrayList<String>();
        ombersleyPlayers = new ArrayList<String>();
        shrewsburyPlayers = new ArrayList<String>();
        smethwickPlayers = new ArrayList<String>();
        wolverhamptonPlayers = new ArrayList<String>();
        picks = new ArrayList<String>();

        db.collection("fixtures").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()){
                    int i = 0;
                    for (QueryDocumentSnapshot document : task.getResult()){
                        String fix = (String) document.get(fixNo.get(Integer.parseInt(HomeActivity.gwNo)));
                        long results = 0;
                        //where scores are given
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

                        //where ratings are made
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
                            inFormTeams.add(fix);
                            i++;
                        }

                        else{
                            teamFixtures.get(teams.indexOf(fix)).setBackgroundColor(Color.parseColor("#0F9D58"));
                            teamFixtures.get(i).setText(fix);
                            teamPremiums.get(i).setText(premium);
                            topPlayerPicks.add(teamPremPlayers.get(teams.indexOf(fix)));
                            inFormTeams.add(fix);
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

            }
        });

        fixtureList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialogBox();
            }
        });

        fixtureTester.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //works out who out of the most inform batsmen has an easy upcoming fixture
                for (int i = 0; i < HomeActivity.highestValueDocumentIDsPlayers.size(); i++) {
                    db.collection("players").document(HomeActivity.highestValueDocumentIDsPlayers.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                            DocumentSnapshot ds = task.getResult();
                            String s = ds.getString("club");
                            if (s.equals("Halesowen")) {
                                halesowenPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Barnt_Green")) {
                                barntGreenPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Moseley")) {
                                moseleyPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Kidderminister")) {
                                kidderministerPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Ombersley")) {
                                ombersleyPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Shrewsbury")) {
                                shrewsburyPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Smethwick")) {
                                smethwickPlayers.add(ds.getString("name"));
                            }
                            if (s.equals("Wolverhampton")) {
                                wolverhamptonPlayers.add(ds.getString("name"));
                            }

                        }
                    });
                }
                //works out who out of the most inform bowlers has an easy upcoming fixture
                for (int y = 0; y < HomeActivity.highestValueDocumentIDsBowlers.size(); y++) {
                    db.collection("playersBowlers").document(HomeActivity.highestValueDocumentIDsBowlers.get(y)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                            DocumentSnapshot dsBowl = task.getResult();
                            String bowl = dsBowl.getString("club");
                            if (bowl.equals("Halesowen")) {
                                halesowenPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Barnt_Green")){
                                barntGreenPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Moseley")){
                                moseleyPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Kidderminister")){
                                kidderministerPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Ombersley")){
                                ombersleyPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Shrewsbury")){
                                shrewsburyPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Smethwick")){
                                smethwickPlayers.add(dsBowl.getString("name"));
                            }
                            if (bowl.equals("Wolverhampton")){
                                wolverhamptonPlayers.add(dsBowl.getString("name"));
                            }
                        }
                    });
                }
                //works out who out of the most inform wicketkeepers has an easy upcoming fixture
                for (int z=0; z<HomeActivity.highestValueDocumentIDsWKs.size(); z++)
                    db.collection("playersWKs").document(HomeActivity.highestValueDocumentIDsWKs.get(z)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                            DocumentSnapshot dsWK = task.getResult();
                            String wk = dsWK.getString("club");
                            if (wk.equals("Halesowen")){
                                halesowenPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Barnt_Green")){
                                barntGreenPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Moseley")){
                                moseleyPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Kidderminister")){
                                kidderministerPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Ombersley")){
                                ombersleyPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Shrewsbury")){
                                shrewsburyPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Smethwick")){
                                ombersleyPlayers.add(dsWK.getString("name"));
                            }
                            if (wk.equals("Wolverhampton")){
                                wolverhamptonPlayers.add(dsWK.getString("name"));
                            }
                        }
                    });
                //works out who out of the most inform all-rounders has an easy upcoming fixture
                for (int x=0; x<HomeActivity.highestValueDocumentIDsARs.size(); x++){
                    db.collection("playersAllRounders").document(HomeActivity.highestValueDocumentIDsARs.get(x)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                            DocumentSnapshot dsAR = task.getResult();
                            String ar = dsAR.getString("club");
                            if (ar.equals("Halesowen")){
                                halesowenPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Barnt_Green")){
                                barntGreenPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Moseley")){
                                moseleyPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Ombersley")){
                                ombersleyPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Kidderminister")){
                                kidderministerPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Shrewsbury")){
                                shrewsburyPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Smethwick")){
                                smethwickPlayers.add(dsAR.getString("name"));
                            }
                            if (ar.equals("Wolverhampton")){
                                wolverhamptonPlayers.add(dsAR.getString("name"));
                            }
                        }
                    });
                }
                ShowPlayersDialogBox();
                }

        });

    }

    private void ShowRecommendationDialog(ArrayList<String> picks){
        Dialog dialog = new Dialog(Fixtures.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.recommenderdialog);
        TextView title = dialog.findViewById(R.id.openerTitleTV1);
        TextView topPicks = dialog.findViewById(R.id.picks1);

        title.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                topPicks.setText(String.join(", ", picks));
            }
        });

        dialog.show();
    }

    private void ShowPlayersDialogBox(){
        picks.clear();
        Dialog dialog = new Dialog(Fixtures.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.playersdialog);
        Button playersDialogBtn = dialog.findViewById(R.id.playersDialogBtn);
        //picks.clear();

        if (inFormTeams.contains("Halesowen")){
            picks.addAll(halesowenPlayers);
        }
        if (inFormTeams.contains("Barnt_Green")){
            picks.addAll(barntGreenPlayers);
        }
        if (inFormTeams.contains("Moseley")){
            picks.addAll(moseleyPlayers);
        }
        if (inFormTeams.contains("Kidderminister")){
            picks.addAll(kidderministerPlayers);
        }
        if (inFormTeams.contains("Ombersley")){
            picks.addAll(ombersleyPlayers);
        }
        if (inFormTeams.contains("Shrewsbury")){
            picks.addAll(shrewsburyPlayers);
        }
        if (inFormTeams.contains("Smethwick")){
            picks.addAll(smethwickPlayers);
        }
        if (inFormTeams.contains("Wolverhampton")){
            picks.addAll(wolverhamptonPlayers);
        }

        playersDialogBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ShowRecommendationDialog(RemoveUnderscores(picks));
            }
        });



        dialog.show();
    }


    private void ShowDialogBox(){
        Dialog dialog = new Dialog(Fixtures.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.fixturedialog);

        TextView topPicks = dialog.findViewById(R.id.picks);
        topPicks.setText(String.join(", ", topPlayerPicks));

        dialog.show();
    }

    private ArrayList<String> RemoveUnderscores(ArrayList<String> picks){
        ArrayList<String> tempPicks = new ArrayList<String>();
        for (String s : picks){
            tempPicks.add(s.replaceAll("_"," "));
        }
        return tempPicks;
    }

}