package com.example.whackamolegame;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * PlayerActivity - Screen for players to enter their name and choose avatar
 */
public class PlayerActivity extends AppCompatActivity {

    // Game Variables
    private TextView tv_playerScore;
    private EditText et_playerName;
    private RadioGroup rg_avatar;
    private int finalScore;

    // Game final Constants
    // Receive name from GameActivity
    public static final String EXTRA_PLAYER_NAME = "player_name";
    // Receive avatar id from GameActivity
    public static final String EXTRA_AVATAR_RES_ID = "player_avatar_res_id";
    // Receive the score from GameActivity
    public static final String EXTRA_FINAL_SCORE = "final_score";

    /**
     * Method called when first created
     * Sets up teh UI and retrieves the score from previous game
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerScore = findViewById(R.id.txtFinalScore);
        et_playerName = findViewById(R.id.edtPlayerName);
        rg_avatar = findViewById(R.id.radioGroupAvatars);

        // Get the score from the intent from GameActivity
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("final_score")) {
            finalScore = intent.getIntExtra("final_score", 0);
            tv_playerScore.setText("Final Score: " + finalScore);
        }

        // Display the actual final score
        tv_playerScore.setText("Score: " + finalScore);

        // Set up the submit button listener
        findViewById(R.id.btnSubmitScore).setOnClickListener(this::onClickSubmit);
    }

    /**
     *Handles submit button click event
     * @param view The button view that was clicked
     */
    public void onClickSubmit(View view) {
        String playerName = et_playerName.getText().toString().trim();

        // Check if player name field is empty
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rg_avatar.getCheckedRadioButtonId();
        int selectedAvatarId = getAvatarResourceFromRadioButtonId(selectedId);
        Drawable playerAvatar = ContextCompat.getDrawable(this, selectedAvatarId);

        // Create player object with score
        Player newPlayer = new Player(playerName, playerAvatar, finalScore);

        // Update leaderboard
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.updateLeaderboard(newPlayer);

        // Navigate leaderboard activity class
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }

    /**
     * Maps RadioButton to corresponding avatar drawable resource IDs
     * @param radioButtonId The ID of the selected RadioButton
     * @return The drawable resource ID for the corresponding avatar color
     */
    private int getAvatarResourceFromRadioButtonId(int radioButtonId) {
        // Use the parameter 'radioButtonId'
        if (radioButtonId == R.id.radioGrey) {
            return R.drawable.img_grey_mole;
        } else if (radioButtonId == R.id.radioBlue) {
            return R.drawable.img_blue_mole;
        } else if (radioButtonId == R.id.radioOrange) {
            return R.drawable.img_orange_mole;
        } else if (radioButtonId == R.id.radioGreen) {
            return R.drawable.img_green_mole;
        } else if (radioButtonId == R.id.radioPurple) {
            return R.drawable.img_purple_mole;
        } else if (radioButtonId == R.id.radioPink) {
            return R.drawable.img_pink_mole;
        }
        // Default avatar if mapping fails
        return R.drawable.img_grey_mole;
    }
}