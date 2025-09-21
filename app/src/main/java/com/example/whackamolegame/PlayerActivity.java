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

public class PlayerActivity extends AppCompatActivity {

    // Variables as in UML
    private TextView tv_playerScore;
    private EditText et_playerName;
    private RadioGroup rg_avatar;
    private int finalScore; // This will be set from the Intent

    public static final String EXTRA_PLAYER_NAME = "player_name";
    public static final String EXTRA_AVATAR_RES_ID = "player_avatar_res_id";
    // Constant to receive the score from GameActivity
    public static final String EXTRA_FINAL_SCORE = "final_score";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerScore = findViewById(R.id.txtFinalScore);
        et_playerName = findViewById(R.id.edtPlayerName);
        rg_avatar = findViewById(R.id.radioGroupAvatars);

        // GET THE SCORE FROM THE INTENT FROM GAMEACTIVITY
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(EXTRA_FINAL_SCORE)) {
            finalScore = intent.getIntExtra(EXTRA_FINAL_SCORE, 0);
            tv_playerScore.setText("Final Score: " + finalScore);
        }

        // The button now uses android:onClick in XML, so we don't need setOnClickListener
        // findViewById(R.id.btnSubmitScore).setOnClickListener(this::onClickSubmit);
    }

    public void onClickSubmit(View view) {
        String playerName = et_playerName.getText().toString().trim();

        if (playerName.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rg_avatar.getCheckedRadioButtonId();
        int selectedAvatarId = getAvatarResourceFromRadioButtonId(selectedId);

        // Check if an avatar was selected
        if (selectedAvatarId == -1) {
            Toast.makeText(this, "Please select an avatar color", Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable playerAvatar = ContextCompat.getDrawable(this, selectedAvatarId);

        // 1. CREATE THE PLAYER OBJECT with the score received from GameActivity
        Player newPlayer = new Player(playerName, playerAvatar, finalScore);

        // 2. UPDATE THE LEADERBOARD
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.updateLeaderboard(newPlayer);

        // 3. NAVIGATE TO THE LEADERBOARD ACTIVITY
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }

    private int getAvatarResourceFromRadioButtonId(int radioButtonId) {
        // Map the new RadioButton IDs to their corresponding drawable resources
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
        // Return -1 if no avatar is selected (mapping fails)
        return -1;
    }
}