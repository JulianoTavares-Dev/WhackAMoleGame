package com.example.whackamolegame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {
    private static final List<Player> players = new ArrayList<>();

    public static void addScore (Player player){
        players.add(player);

        //sort highest score first
        Collections.sort(players, Comparator.comparingInt(Player::getScore).reversed());
    }

    public static List<Player> getScores(){
        return players;
    }
}
