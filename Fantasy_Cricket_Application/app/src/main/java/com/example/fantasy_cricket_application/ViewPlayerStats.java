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

//this screen allows the users to view general information of players
public class ViewPlayerStats extends AppCompatActivity {

    private ListView playerStatsLV;
    private String positionSelected;
    private Button viewStatsBackBtn;
    FirebaseFirestore db;
    ArrayList<CricketPlayer> players = new ArrayList<>();
    private ArrayAdapter<CricketPlayer> adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_player_stats);
        this.setTitle("View general player statistics");

        db = FirebaseFirestore.getInstance();
        positionSelected = getIntent().getStringExtra("positionSelected");
        playerStatsLV = findViewById(R.id.playerStatsLV);
        viewStatsBackBtn = findViewById(R.id.viewStatsBackBtn);
        adapter = new ViewPlayerStats.PlayerAdapter(this, new ArrayList<CricketPlayer>());

        db.collection(positionSelected).get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    CricketPlayer p = qdoc.toObject(CricketPlayer.class);
                    players.add(p);
                }

                adapter.addAll(players);
            }
        });

        playerStatsLV.setAdapter(adapter);

        viewStatsBackBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewPlayerStats.this, PlayerStats.class));
                finish();
            }
        });

    }

    class PlayerAdapter extends ArrayAdapter<CricketPlayer>{

        ArrayList<CricketPlayer> players;
        PlayerAdapter(Context context, ArrayList<CricketPlayer> players){
            super(context, 0, players);
            this.players = players;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null){
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.playerstats_list_item, parent, false);
            }

            TextView playerName = convertView.findViewById(R.id.nameStatsTV);
            TextView playerClub = convertView.findViewById(R.id.clubStatsTV);
            TextView playerPrice = convertView.findViewById(R.id.priceStatsTV);
            TextView playerPoints = convertView.findViewById(R.id.gwPointsStatsTV);

            CricketPlayer p = players.get(position);
            playerName.setText((p.getName()));
            playerClub.setText((p.getClub()));
            playerPrice.setText(p.getPrice());
            playerPoints.setText(p.getGwPoints());

            return convertView;
        }
    }


}


