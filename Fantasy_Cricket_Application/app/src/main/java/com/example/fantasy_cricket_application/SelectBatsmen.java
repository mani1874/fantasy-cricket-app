package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SelectBatsmen extends AppCompatActivity {

    FirebaseFirestore db;
    //private Button selectBatsman;
    private ListView batsmenLV;
    ArrayList<Player> players = new ArrayList<>();
    private ArrayAdapter<Player> adapter;
    private String emailID = RegisterActivity.getEmailID();
    private String batsmenSelected;
    private String currentBudget;
    private String price;
    private Button test;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_batsmen);
        batsmenLV = findViewById(R.id.batsmenLV);
        //selectBatsman = findViewById(R.id.selectBatsman);
        db = FirebaseFirestore.getInstance();
        test = findViewById(R.id.testButton);
        batsmenSelected = getIntent().getStringExtra("batsmenSelected");
        //adapter = new ArrayAdapter<Player>(
        //        this,
        //        android.R.layout.simple_list_item_1,
        //        new ArrayList<Player>()
        //);
        adapter = new PlayerAdapter(this, new ArrayList<Player>());

        db.collection("players").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                //ArrayList<Player> players = new ArrayList<>();
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    Player p = qdoc.toObject(Player.class);
                    players.add(p);
                }

                adapter.addAll(players);
            }
        });

        batsmenLV.setAdapter(adapter);

        batsmenLV.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String p = batsmenLV.getItemAtPosition(i).toString();
                p = p.replaceAll("\\s.*", "");
                //Toast.makeText(SelectBatsmen.this, IntermediatePage.budget, Toast.LENGTH_SHORT).show();
                db.collection("teams").document(emailID).update(batsmenSelected,p);
                updateBudget(p);
                //updateBudgetdb();
                Intent startIntent = new Intent(SelectBatsmen.this, CreateTeam.class);
                startIntent.putExtra("batsmenSelected", batsmenSelected);
                startActivity(startIntent);
                finish();
            }
        });

        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(SelectBatsmen.this, IntermediatePage.budget, Toast.LENGTH_SHORT).show();
            }
        });


    }

    private void updateBudgetdb() {
        //update budget in db
        Map<String,Object> newBudget = new HashMap<>();
        newBudget.put("teamBudget",IntermediatePage.budget);
        db.collection("teams").document(emailID).update(newBudget);
    }

    private void updateBudget(String selectedPlayer) {
        db.collection("players").document(selectedPlayer).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                price = ds.getString("price");
                if (price != null) {
                    int numPrice = Integer.parseInt(price);
                    int numBudget = Integer.parseInt(IntermediatePage.budget) - numPrice;
                    System.out.println(IntermediatePage.budget);
                    IntermediatePage.budget = Integer.toString(numBudget);
                    System.out.println(numPrice);
                    System.out.println(IntermediatePage.budget);
                    //updateBudgetdb();
                    Map<String,Object> newBudget = new HashMap<>();
                    newBudget.put("teamBudget",IntermediatePage.budget);
                    db.collection("teams").document(emailID).update(newBudget);
                }
            }
        });

    }

    class PlayerAdapter extends ArrayAdapter<Player>{

        ArrayList<Player> players;
        PlayerAdapter(Context context, ArrayList<Player> players){
            super(context, 0, players);
            this.players = players;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null){
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.player_list_item, parent, false);
            }

            TextView playerName = convertView.findViewById(R.id.nameTV);
            TextView playerClub = convertView.findViewById(R.id.clubTV);
            TextView playerPrice = convertView.findViewById(R.id.priceTV);

            Player p = players.get(position);
            playerName.setText((p.getName()));
            playerClub.setText((p.getClub()));
            playerPrice.setText(p.getPrice());

            return convertView;
        }
    }

}

