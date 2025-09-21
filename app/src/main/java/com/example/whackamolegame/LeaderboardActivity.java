package com.example.whackamolegame;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;


/**
 * LeaderboardActivity - Displays the top scores from the game
 */
public class LeaderboardActivity extends AppCompatActivity {

    /**
     * Called when activity is first created
     * Sets up leaderboard UI and populates with player data
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // Get the leaderboard instance
        Leaderboard leaderboard = Leaderboard.getInstance();
        ArrayList<Player> players = leaderboard.getLeaderboard();

        // Update the static leaderboard entries
        updateLeaderboardEntries(players);
    }

    /**
     * Populates leaderboard UI with player data
     * Handles up to 5 entries and hides unused slots
     * @param players list of player objects to display
     */
    private void updateLeaderboardEntries(ArrayList<Player> players) {

        // Arrays to hold all the view references
        ImageView[] avatarViews = {
                findViewById(R.id.iv_leaderboard_avatar1),
                findViewById(R.id.iv_leaderboard_avatar2),
                findViewById(R.id.iv_leaderboard_avatar3),
                findViewById(R.id.iv_leaderboard_avatar4),
                findViewById(R.id.iv_leaderboard_avatar5)
        };

        TextView[] nameViews = {
                findViewById(R.id.tv_leaderboard_name1),
                findViewById(R.id.tv_leaderboard_name2),
                findViewById(R.id.tv_leaderboard_name3),
                findViewById(R.id.tv_leaderboard_name4),
                findViewById(R.id.tv_leaderboard_name5)
        };

        TextView[] scoreViews = {
                findViewById(R.id.tv_leaderboard_score1),
                findViewById(R.id.tv_leaderboard_score2),
                findViewById(R.id.tv_leaderboard_score3),
                findViewById(R.id.tv_leaderboard_score4),
                findViewById(R.id.tv_leaderboard_score5)
        };

        // Populate up to 5 entries
        int entriesToShow = Math.min(players.size(), 5);

        for (int i = 0; i < entriesToShow; i++) {
            Player player = players.get(i);
            avatarViews[i].setImageDrawable(player.getPlayerAvatar());
            nameViews[i].setText(player.getPlayerName());
            scoreViews[i].setText(String.valueOf(player.getPlayerScore()));
        }

        // Hide any unused entries (if there are less than 5 players)
        for (int i = entriesToShow; i < 5; i++) {
            avatarViews[i].setVisibility(android.view.View.GONE);
            nameViews[i].setVisibility(android.view.View.GONE);
            scoreViews[i].setVisibility(android.view.View.GONE);

            // Also hide the container LinearLayout for this entry
            android.view.View entryContainer = (android.view.View) avatarViews[i].getParent();
            if (entryContainer != null) {
                entryContainer.setVisibility(android.view.View.GONE);
            }
        }
    }
}
