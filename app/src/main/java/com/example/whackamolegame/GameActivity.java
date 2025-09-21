package com.example.whackamolegame;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;
    private ImageView[] moles = new ImageView[9];
    private TextView scoreTextView, timerTextView; // Renamed for clarity (optional)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // !!! CRITICAL FIX: Corrected the findViewById IDs !!!
        scoreTextView = findViewById(R.id.txtScore); // Finds the SCORE display
        timerTextView = findViewById(R.id.txtTimer); // Finds the TIMER display

        // Connect the 9 ImageViews
        moles[0] = findViewById(R.id.imgMole0);
        moles[1] = findViewById(R.id.imgMole1);
        moles[2] = findViewById(R.id.imgMole2);
        moles[3] = findViewById(R.id.imgMole3);
        moles[4] = findViewById(R.id.imgMole4);
        moles[5] = findViewById(R.id.imgMole5);
        moles[6] = findViewById(R.id.imgMole6);
        moles[7] = findViewById(R.id.imgMole7);
        moles[8] = findViewById(R.id.imgMole8);

        ArrayList<ImageView> moleViewsList = new ArrayList<>(Arrays.asList(moles));

        // Initialize GameLogic with the correct TextViews
        gameLogic = new GameLogic(this, moleViewsList, scoreTextView, timerTextView);

        // Set Click Listeners for each ImageView
        for (int i = 0; i < moles.length; i++) {
            final int index = i;
            moles[i].setOnClickListener(v -> gameLogic.onMoleWhacked(index));
        }

        // Start the game
        gameLogic.startGame();
    }

    /**
     * Called by GameLogic when the game finishes.
     * This is a callback method not shown in the UML but necessary for communication.
     */
    public void onGameEnd() {
        // Check if the activity is finishing or destroyed to avoid unnecessary operations
        if (isFinishing() || isDestroyed()) {
            return;
        }

        // Retrieve player info from the Intent
        String playerName = getIntent().getStringExtra("player_name");
        int avatarResId = getIntent().getIntExtra("player_avatar_res_id", -1); // Use -1 as invalid ID
        int finalScore = gameLogic.getCurrentScore();

        // Handle the avatar Drawable safely
        Drawable avatarDrawable;
        if (avatarResId != -1) {
            avatarDrawable = ContextCompat.getDrawable(this, avatarResId);
        } else {
            // Use a default avatar if none was provided
            avatarDrawable = ContextCompat.getDrawable(this, R.drawable.img_grey_mole); // Ensure this default exists
        }

        // Create the Player object
        Player player = new Player(playerName, avatarDrawable, finalScore);

        // Navigate to the leaderboard screen
        Intent intent = new Intent(GameActivity.this, PlayerActivity.class);
        // Pass the final score to PlayerActivity
        intent.putExtra("final_score", gameLogic.getCurrentScore());
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Ensure the game logic cleans up to prevent memory leaks
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
