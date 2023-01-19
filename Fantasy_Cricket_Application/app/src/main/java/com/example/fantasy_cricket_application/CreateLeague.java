package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

//import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateLeague extends AppCompatActivity {

    private EditText leagueName;
    private Button createLeague;
    private Button createLeagueBackBtn;
    private ImageView createLeagueBack;
    private String owner = LoginActivity.getEmail();
    private List<String> membersArray = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_league);
        this.setTitle("Create league");
        leagueName = findViewById(R.id.nameEditText);
        createLeague = findViewById(R.id.createLeagueButton);
        createLeagueBackBtn = findViewById(R.id.createLeagueBackBtn);
        createLeagueBack = findViewById(R.id.createLeagueBackIV);
        membersArray.add(owner);
        db = FirebaseFirestore.getInstance();


        createLeague.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String txt_leagueName = leagueName.getText().toString();
                //Toast.makeText(CreateLeague.this, txt_leagueName, Toast.LENGTH_SHORT).show();
                if (txt_leagueName.isEmpty()){
                    Toast.makeText(CreateLeague.this, "Please enter a league name", Toast.LENGTH_SHORT).show();
                }
                else{
                    saveLeague(txt_leagueName, owner, membersArray);
                    updateLeagueCode(txt_leagueName);
                    updateUsersLeagues(owner, txt_leagueName);
                    startActivity(new Intent(CreateLeague.this, HomeActivity.class));
                    finish();
                }
            }
        });

        createLeagueBackBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(CreateLeague.this, HomeActivity.class));
                finish();
            }
        });

        createLeagueBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(CreateLeague.this, HomeActivity.class));
                finish();
            }
        });

    }

    private void updateUsersLeagues(String owner, String txt_leagueName) {
        db.collection("user").whereEqualTo("email", owner).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful() && !task.getResult().isEmpty()){
                    DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                    String documentID = documentSnapshot.getId();
                    DocumentReference docRef = db.collection("user").document(documentID);
                    docRef.update("leagues", FieldValue.arrayUnion(txt_leagueName));
                }
            }
        });
    }

    private void updateLeagueCode(String txt_leagueName) {

        db.collection("leagues").whereEqualTo("leagueName", txt_leagueName)
                .get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful() && !task.getResult().isEmpty()){
                            DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                            String documentID = documentSnapshot.getId();

                            Map<String,Object> leagueCode = new HashMap<>();
                            leagueCode.put("code", documentID);

                            db.collection("leagues").document(documentID).update(leagueCode);

                            //DocumentReference docRef = db.collection("leagues").document(documentID);
                            //docRef.update("members", FieldValue.arrayUnion("leagueCreator"));
                        }
                    }
                });

    }

    private void saveLeague(String txt_leagueName, String owner, List<String> membersArray) {
        Map<String,Object> league = new HashMap<>();
        league.put("leagueName", txt_leagueName);
        league.put("owner", owner);
        league.put("code", "n/a");
        league.put("members", this.membersArray);
        db.collection("leagues").add(league);
    }



}