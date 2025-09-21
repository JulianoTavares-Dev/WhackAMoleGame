package com.example.whackamolegame;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Leaderboard - Singleton class that manages the game's high scores
 * Maintains a list of top players
 */
public class Leaderboard {

    // Singleton Instance
    private static Leaderboard leaderboardinstance;
    private ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 10;

    // Constructor - Initialises an empty leaderboard
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    // Creates instance if it doesn't exist
    public static Leaderboard getInstance() {
        if (leaderboardinstance == null) {
            leaderboardinstance = new Leaderboard();
        }
        return leaderboardinstance;
    }

    // Adds new player to the leaderboard and maintains the top score
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // Sort descending by score
        Collections.sort(leaderboard, (p1, p2) -> Integer.compare(p2.getPlayerScore(), p1.getPlayerScore()));
        // Trim to max size
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard = new ArrayList<>(leaderboard.subList(0, MAX_LEADERBOARD_SIZE));
        }
    }

    // Retrieves current leaderboard data
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }

}
