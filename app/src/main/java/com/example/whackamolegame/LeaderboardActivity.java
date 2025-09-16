package com.example.whackamolegame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.widget.TextView;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        TextView tvLeaderboardTitle = findViewById(R.id.tvLeaderboardTitle);

        StringBuilder sb = new StringBuilder("Leaderboard:\n\n");
        for (Player p : Leaderboard.getScores()){
            sb.append(p.getName())
                    .append(" - ")
                    .append(p.getScore())
                    .append("\n");
        }

        tvLeaderboardTitle.setText(sb.toString());
    }
}