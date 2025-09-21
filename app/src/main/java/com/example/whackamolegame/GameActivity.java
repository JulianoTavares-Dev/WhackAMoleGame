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


/**
 * GameActivity - Main game screen where the Whack-A-Mole game is played
 * Handles UI setup, game initialisation, and navigation to leaderboard screen
 */
public class GameActivity extends AppCompatActivity {

    // Game Logic controller
    private GameLogic gameLogic;

    //Array for 9 mole imageViews
    private ImageView[] moles = new ImageView[9];

    //TextViews for displaying game info
    private TextView scoreTextView, timerTextView;

    /**
     * Called when the activity is created
     * Sets up the game UI and initialises game logic
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Initialise score and timer TextViews from layout
        scoreTextView = findViewById(R.id.txtScore);
        timerTextView = findViewById(R.id.txtTimer);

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

        // Initialise GameLogic with the correct TextViews
        gameLogic = new GameLogic(this, moleViewsList, scoreTextView, timerTextView);

        // Set Click Listeners for each mole ImageView
        for (int i = 0; i < moles.length; i++) {
            final int index = i;
            moles[i].setOnClickListener(v -> gameLogic.onMoleWhacked(index));
        }

        // Start game
        gameLogic.startGame();
    }

    /**
     * Called by GameLogic when the game finishes
     * This is a callback method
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
            // Use a default avatar if none was provided (grey mole img)
            avatarDrawable = ContextCompat.getDrawable(this, R.drawable.img_grey_mole);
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

    /**
     * Called when activity is destroyed
     * Ensures proper cleanup of game resources to prevent memory issues
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Ensure the game logic cleans up everything
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
