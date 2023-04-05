package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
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

import javax.annotation.Nullable;

//this class allows the users to view gameweek stats of bowlers
public class ViewBowlerGWStats extends AppCompatActivity {

    private ListView bowlerGWStatsLV;
    FirebaseFirestore db;
    ArrayList<BowlerGW> players = new ArrayList<>();
    private ArrayAdapter<BowlerGW> adapter;
    private Button bowlerGWBack;
    ArrayList<String> collection = new ArrayList<String>(Arrays.asList("playersBowlersGW1","playersBowlersGW2","playersBowlersGW3"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_bowler_gwstats);
        this.setTitle("View Bowler GW stats");

        bowlerGWStatsLV = findViewById(R.id.bowlergwLV);
        db = FirebaseFirestore.getInstance();
        adapter = new ViewBowlerGWStats.PlayerAdapter(this, new ArrayList<BowlerGW>());
        bowlerGWBack = findViewById(R.id.bowlGWBackBtn);

        db.collection(collection.get(Integer.parseInt(HomeActivity.gwNo)-1)).get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    ViewBowlerGWStats.BowlerGW p = qdoc.toObject(ViewBowlerGWStats.BowlerGW.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        bowlerGWStatsLV.setAdapter(adapter);

        bowlerGWBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewBowlerGWStats.this, PlayerStats.class));
                finish();
            }
        });

    }


    class PlayerAdapter extends ArrayAdapter<BowlerGW> {
        ArrayList<BowlerGW> players;
        PlayerAdapter(Context context, ArrayList<BowlerGW> players){
            super(context, 0, players);
            this.players = players;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
            if (convertView == null){
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.bowlerstats_list_item, parent, false);
            }

            TextView playerName = convertView.findViewById(R.id.bowlNameTV);
            TextView playerWickets = convertView.findViewById(R.id.bowlWicketsTV);
            TextView playerMaidens = convertView.findViewById(R.id.bowlMaidensTV);
            TextView playerWicketMaidens = convertView.findViewById(R.id.bowlWMaidensTV);

            BowlerGW p = players.get(position);
            playerName.setText(p.getName());
            playerWickets.setText(p.getWickets());
            playerMaidens.setText(p.getMaidens());
            playerWicketMaidens.setText(p.getWicket_Maidens());

            return convertView;
        }
    }

    public static class BowlerGW{
        private String name;
        private String wickets;
        private String maidens;
        private String wicket_maidens;

        public BowlerGW(){}

        public BowlerGW(String name, String wickets, String maidens, String wicket_maidens){
            this.name = name;
            this.wickets = wickets;
            this.maidens = maidens;
            this.wicket_maidens = wicket_maidens;
        }

        public String getName() {
            return name;
        }

        public String getWickets() {
            return wickets;
        }

        public String getMaidens() {
            return maidens;
        }

        public String getWicket_Maidens() {
            return wicket_maidens;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setWickets(String wickets){
            this.wickets = wickets;
        }

        public void setMaidens(String maidens){
            this.maidens = maidens;
        }

        public void setWicketMaidens(String wicket_maidens){
            this.wicket_maidens = wicket_maidens;
        }

        @Override
        public String toString() {
            return this.name + " " + this.wickets + " " + this.maidens + " " + this.wicket_maidens + " ";
        }
    }

}