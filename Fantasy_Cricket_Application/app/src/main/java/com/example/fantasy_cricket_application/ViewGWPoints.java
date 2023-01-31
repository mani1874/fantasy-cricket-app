package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ViewGWPoints extends AppCompatActivity {

    private TextView txtBat1Name;
    private TextView txtBat2Name;
    private TextView txtBat3Name;
    private TextView txtBat4Name;
    private TextView txtBowl1Name;
    private TextView txtBowl2Name;
    private TextView txtBowl3Name;
    private TextView txtWKName;
    private TextView txtAR1Name;
    private TextView txtAR2Name;
    private TextView txtAR3Name;

    private TextView txtB1Points;
    private TextView txtB2Points;
    private TextView txtB3Points;
    private TextView txtB4Points;
    private TextView txtBL1Points;
    private TextView txtBL2Points;
    private TextView txtBL3Points;
    private TextView txtWKPoints;
    private TextView txtARPoints1;
    private TextView txtARPoints2;
    private TextView txtARPoints3;

    private ArrayList<TextView> tvBatPoints;
    private ArrayList<TextView> tvBowlPoints;
    private ArrayList<TextView> tvARPoints;
    private ArrayList<TextView> tvWKPoints;
    private Button viewHome;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_gwpoints);
        this.setTitle("View gameweek points");
        txtBat1Name = findViewById(R.id.txtViewBat1);
        txtBat2Name = findViewById(R.id.txtViewBat2);
        txtBat3Name = findViewById(R.id.txtViewBat3);
        txtBat4Name = findViewById(R.id.txtViewBat4);
        txtBowl1Name = findViewById(R.id.txtViewBowl1);
        txtBowl2Name = findViewById(R.id.txtViewBowl2);
        txtBowl3Name = findViewById(R.id.txtViewBowl3);
        txtWKName = findViewById(R.id.txtViewWK);
        txtAR1Name = findViewById(R.id.txtViewAR1);
        txtAR2Name = findViewById(R.id.txtViewAR2);
        txtAR3Name = findViewById(R.id.txtViewAR3);

        txtB1Points = findViewById(R.id.txtB1Points);
        txtB2Points = findViewById(R.id.txtB2Points);
        txtB3Points = findViewById(R.id.txtB3Points);
        txtB4Points = findViewById(R.id.txtB4Points);
        txtBL1Points = findViewById(R.id.txtBLPoints1);
        txtBL2Points = findViewById(R.id.txtBLPoints2);
        txtBL3Points = findViewById(R.id.txtBLPoints3);
        txtWKPoints = findViewById(R.id.txtWKPoints);
        txtARPoints1 = findViewById(R.id.txtARPoints1);
        txtARPoints2 = findViewById(R.id.txtARPoints2);
        txtARPoints3 = findViewById(R.id.txtARPoints3);
        viewHome = findViewById(R.id.viewHometBtn);
        tvBatPoints = new ArrayList<>(Arrays.asList(txtB1Points,txtB2Points,txtB3Points,txtB4Points));
        tvBowlPoints = new ArrayList<>(Arrays.asList(txtBL1Points,txtBL2Points,txtBL3Points));
        tvARPoints = new ArrayList<>(Arrays.asList(txtARPoints1,txtARPoints2,txtARPoints3));
        tvWKPoints = new ArrayList<>(Arrays.asList(txtWKPoints));


        db = FirebaseFirestore.getInstance();

        db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                txtBat1Name.setText(ds.getString("batsmen1"));
                txtBat2Name.setText(ds.getString("batsmen2"));
                txtBat3Name.setText(ds.getString("batsmen3"));
                txtBat4Name.setText(ds.getString("batsmen4"));
                txtBowl1Name.setText(ds.getString("bowler1"));
                txtBowl2Name.setText(ds.getString("bowler2"));
                txtBowl3Name.setText(ds.getString("bowler3"));
                txtWKName.setText(ds.getString("wicketKeeper"));
                txtAR1Name.setText(ds.getString("allRounder1"));
                txtAR2Name.setText(ds.getString("allRounder2"));
                txtAR3Name.setText(ds.getString("allRounder3"));
            }
        });

        try {
            LoadBatsmenData(HomeActivity.playersList.subList(3,7));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            LoadBowlerData(HomeActivity.playersList.subList(7,10));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            LoadARData(HomeActivity.playersList.subList(0,3));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        LoadWKData(HomeActivity.playersList.subList(10,11));

        viewHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewGWPoints.this, HomeActivity.class));
                finish();
            }
        });

    }

    private void LoadBatsmenData(List listBat) throws InterruptedException {
        final int[] iBat = {0};
        for (int i=0;i < listBat.size();i++){
            Thread.sleep(50);
            //System.out.println(listBat.get(i));
            db.collection("players").document((String)listBat.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String batterPoints = ds.getString("gwPoints");
                    System.out.println(batterPoints);
                    tvBatPoints.get(iBat[0]).setText(batterPoints);
                    iBat[0]++;
                }
            });
        }
    }

    private void LoadBowlerData(List listBowl) throws InterruptedException {
        final int[] iBowl = {0};
        for (int i=0;i < listBowl.size();i++){
            Thread.sleep(50);
            db.collection("playersBowlers").document((String)listBowl.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String bowlerPoints = ds.getString("gwPoints");
                    tvBowlPoints.get(iBowl[0]).setText(bowlerPoints);
                    iBowl[0]++;
                }
            });
        }
    }

    private void LoadARData(List listAR) throws InterruptedException {
        final int[] iAR = {0};
        for (int i=0;i < listAR.size();i++){
            Thread.sleep(50);
            db.collection("playersAllRounders").document((String) listAR.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String arPoints = ds.getString("gwPoints");
                    tvARPoints.get(iAR[0]).setText(arPoints);
                    iAR[0]++;
                }
            });
        }
    }

    private void LoadWKData(List listWK) {
        final int[] iWK = {0};
        for (int i=0;i < listWK.size();i++){
            //Thread.sleep(50);
            db.collection("playersWKs").document((String) listWK.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String wkPoints = ds.getString("gwPoints");
                    tvWKPoints.get(iWK[0]).setText(wkPoints);
                    iWK[0]++;
                }
            });
        }
    }

}