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
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Arrays;

//this class allows the users to view gameweek stats of all-rounders
public class ViewAllRounderGWStats extends AppCompatActivity {

    private ListView allRounderGWStatsLV;
    FirebaseFirestore db;
    private Button arGWStatsBack;
    ArrayList<AllRounderGW> players = new ArrayList<>();
    private ArrayAdapter<AllRounderGW> adapter;
    ArrayList<String> collection = new ArrayList<String>(Arrays.asList("playersAllRoundersGW1","playersAllRoundersGW2","playersAllRoundersGW3"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_rounder_gwstats);
        this.setTitle("View AR GW Stats");

        allRounderGWStatsLV = findViewById(R.id.arGWStatsLV);
        db = FirebaseFirestore.getInstance();
        arGWStatsBack = findViewById(R.id.arGWStatsBackBtn);
        adapter = new ViewAllRounderGWStats.PlayerAdapter(this, new ArrayList<AllRounderGW>());

        db.collection(collection.get(Integer.parseInt(HomeActivity.gwNo)-1)).get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    AllRounderGW p = qdoc.toObject(ViewAllRounderGWStats.AllRounderGW.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        allRounderGWStatsLV.setAdapter(adapter);

        arGWStatsBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewAllRounderGWStats.this, PlayerStats.class));
                finish();
            }
        });

    }

    class PlayerAdapter extends ArrayAdapter<AllRounderGW>{
        ArrayList<AllRounderGW> players;
        PlayerAdapter(Context context, ArrayList<AllRounderGW> players){
            super(context, 0, players);
            this.players = players;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
            if (convertView == null){
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.arstats_list_item, parent, false);
            }

            TextView playerName = convertView.findViewById(R.id.arStatsNameTV);
            TextView playerCatches = convertView.findViewById(R.id.arStatsCatchesTV);
            TextView playerRuns = convertView.findViewById(R.id.arStatsRunsTV);
            TextView playerWickets = convertView.findViewById(R.id.arStatsWicketsTV);

            AllRounderGW p = players.get(position);
            playerName.setText(p.getName());
            playerCatches.setText(p.getCatches());
            playerRuns.setText(p.getruns());
            playerWickets.setText(p.getWickets());

            return convertView;
        }

    }

    public static class AllRounderGW{
        private String name;
        private String catches;
        private String Runs;
        private String wickets;

        public AllRounderGW(){
        }

        public AllRounderGW(String name,String catches,String runs,String wickets){
            this.name = name;
            this.catches = catches;
            this.Runs = runs;
            this.wickets = wickets;
        }

        public String getName() {
            return name;
        }

        public String getCatches() {
            return catches;
        }

        public String getruns(){
            return Runs;
        }

        public String getWickets() {
            return wickets;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setCatches(String catches){
            this.catches = catches;
        }

        public void setRuns(String runs){
            this.Runs = runs;
        }

        public void setWickets(String wickets) {
            this.wickets = wickets;
        }

        @Override
        public String toString() {
            return this.name + " " + this.catches + " " + this.Runs + " " + this.wickets;
        }
    }

}