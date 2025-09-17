package com.example.whackamolegame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;
import android.widget.ImageView;

public class GameActivity extends AppCompatActivity {

    private ImageView[] moleImages = new ImageView[9];
    private TextView tvScore, tvTimer;
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvScore = findViewById(R.id.tvScore);
        tvTimer = findViewById(R.id.tvTimer);

        // connect the 9 buttons
        moleImages[0] = findViewById(R.id.imgMole0);
        moleImages[1] = findViewById(R.id.imgMole1);
        moleImages[2] = findViewById(R.id.imgMole2);
        moleImages[3] = findViewById(R.id.imgMole3);
        moleImages[4] = findViewById(R.id.imgMole4);
        moleImages[5] = findViewById(R.id.imgMole5);
        moleImages[6] = findViewById(R.id.imgMole6);
        moleImages[7] = findViewById(R.id.imgMole7);
        moleImages[8] = findViewById(R.id.imgMole8);

        gameLogic = new GameLogic(moleImages, tvScore, tvTimer, this::onGameEnd);

        // Set Click Listeners for each imageview
        for (int i = 0; i < moleImages.length; i++){
            int index = i;
            moleImages[i].setOnClickListener(v -> {
                // Handle mole whack
                gameLogic.onMoleWhacked(index);
            });
        }

        gameLogic.startGame();
    }

    private void onGameEnd(){
        String playerName = getIntent().getStringExtra(PlayerActivity.EXTRA_PLAYER_NAME);
        int finalScore = gameLogic.getScore();

        // Save to leaderboard
        Leaderboard.addScore(this, new Player(playerName, finalScore));

        // Go to leaderboard screen
        Intent intent = new Intent(GameActivity.this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }
}