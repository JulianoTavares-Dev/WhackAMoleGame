package com.example.whackamolegame;

import java.util.ArrayList;
import java.util.Collections;

public class Leaderboard {

    // Fields from UML
    private static Leaderboard leaderboardinstance;
    private ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 10; // Assuming this value

    // Private constructor from UML
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    // getInstance method FROM UML - NO PARAMETERS
    public static Leaderboard getInstance() {
        if (leaderboardinstance == null) {
            leaderboardinstance = new Leaderboard();
        }
        return leaderboardinstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // Sort descending by score
        Collections.sort(leaderboard, (p1, p2) -> Integer.compare(p2.getPlayerScore(), p1.getPlayerScore()));
        // Trim to max size
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard = new ArrayList<>(leaderboard.subList(0, MAX_LEADERBOARD_SIZE));
        }
        // saveScores(); // REMOVED - Cannot persist Drawables easily
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }

    // REMOVED saveScores() and loadScores()
}
