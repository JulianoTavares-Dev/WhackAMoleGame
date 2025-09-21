package com.example.whackamolegame;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;

/**
 * MainActivity - Main entry point and home screen of game
 * Provides navigation to the game screen and leaderboard screen
 * Serves as the launch activity for the app
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Called when the activity is first created
     * @param savedInstanceState Bundle constaining previous state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set main menu layout
        setContentView(R.layout.activity_main);

    }

    /**
     * Handles click events for the PLay game button
     * @param view The Button view that was clicked
     */
    public void onClickPlay(View view){
        startActivity(new Intent(MainActivity.this, GameActivity.class));
    }

    /**
     * Handles click events for the Leaderboard button
     * @param view The Button view that was clicked
     */
    public void onCLickLeaderboard(View view){
        startActivity(new Intent(MainActivity.this, LeaderboardActivity.class));
    }
}