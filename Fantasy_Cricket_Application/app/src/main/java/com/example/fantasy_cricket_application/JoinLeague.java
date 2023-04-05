package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

//This class concerns the 'joining a league' feature
public class JoinLeague extends AppCompatActivity {

    private EditText leagueCodeEntry;
    private Button joinLeague;
    private Button backButton;
    private String userEmail;
    private String nameLeague;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_join_league);
        this.setTitle("Join league");
        leagueCodeEntry = findViewById(R.id.leagueCodeEntry);
        joinLeague = findViewById(R.id.joinLeagueBtn);
        backButton = findViewById(R.id.joinLeagueBack);
        userEmail = LoginActivity.getEmail();
        db = FirebaseFirestore.getInstance();

        joinLeague.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String txt_leagueCodeEntry = leagueCodeEntry.getText().toString();
                //basic validation
                if (TextUtils.isEmpty(txt_leagueCodeEntry)) {
                    Toast.makeText(JoinLeague.this, "You haven't entered a code!", Toast.LENGTH_SHORT).show();
                } else {
                    joinLeagueWithCode(userEmail, txt_leagueCodeEntry);
                    startActivity(new Intent(JoinLeague.this, HomeActivity.class));
                    finish();
                }
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(JoinLeague.this, HomeActivity.class));
                finish();
            }
        });

    }

    //finds the league name based on the code entered by the user
    private String findLeagueName(String userEmail, String txt_leagueCodeEntry){
        db.collection("leagues").whereEqualTo("code",txt_leagueCodeEntry).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()){
                    for (QueryDocumentSnapshot document : task.getResult()){
                        nameLeague = document.getString("leagueName");
                    }
                }
            }
        });
        return nameLeague;
    }

    private void updateUsersLeagues(String userEmail, String txt_leagueCodeEntry) {
        //find the league name using the league code
        nameLeague = findLeagueName(userEmail, txt_leagueCodeEntry);
        //add the league name to the user's list of leagues
        db.collection("user").whereEqualTo("email", userEmail).get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful() && !task.getResult().isEmpty()){
                    DocumentSnapshot documentSnapshot = task.getResult().getDocuments().get(0);
                    String documentID = documentSnapshot.getId();
                    DocumentReference docRef = db.collection("user").document(documentID);
                    docRef.update("leagues", FieldValue.arrayUnion(nameLeague));
                }
            }
        });

    }



    private void joinLeagueWithCode(String userEmail, String txt_leagueCodeEntry) {
        DocumentReference docRef = db.collection("leagues").document(txt_leagueCodeEntry);
        docRef.update("members", FieldValue.arrayUnion(userEmail)).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()){
                    Toast.makeText(JoinLeague.this, "You have successfully entered this league!", Toast.LENGTH_SHORT).show();
                    updateUsersLeagues(userEmail, txt_leagueCodeEntry);
                }
                else{
                    Toast.makeText(JoinLeague.this, "Unable to enter league", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}