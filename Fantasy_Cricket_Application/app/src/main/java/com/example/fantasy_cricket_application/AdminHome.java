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
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Arrays;

public class AdminHome extends AppCompatActivity {

    private Button updateBatsmen;
    private Button nextGWBtn;
    FirebaseFirestore db;
    ArrayList<String> players;
    private String runs, sixes, fours, twos;
    private String gwPoints;
    private String name;
    public String gameweekNo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        players = new ArrayList<String>(Arrays.asList("playersGW1", "playersGW2", "playersGW3"));
        updateBatsmen = findViewById(R.id.updateBatsmenBtn);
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
                                name = (String) document.get("name");
                                updateBatsmenPoints(name);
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
                gwPoints = Integer.toString((Integer.parseInt(runs) * 2) + (Integer.parseInt(sixes) * 3) + (Integer.parseInt(fours) * 2) + (Integer.parseInt(twos)));
                //System.out.println(runs);
                //System.out.println(name);
                db.collection("players").document(name).update("gwPoints",gwPoints);
            }
        });

    }
}