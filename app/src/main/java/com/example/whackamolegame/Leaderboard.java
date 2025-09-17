package com.example.whackamolegame;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {
    private static final String PREFS_NAME = "leaderboard_prefs";
    private static final String KEY_SCORES = "scores";

    private static final List<Player> players = new ArrayList<>();

    public static void addScore (Context context, Player player){
        players.add(player);

        //sort highest score first
        Collections.sort(players, Comparator.comparingInt(Player::getScore).reversed());

        saveScores(context);
    }

    public static List<Player> getScores(Context context){
        if (players.isEmpty()){
            loadScores(context);
        }
        return players;
    }

    // save to SharedPreferences as JSON
    private static void saveScores(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        JSONArray jsonArray = new JSONArray();
        try {
            for (Player p : players){
                JSONObject obj = new JSONObject();
                obj.put("name", p.getName());
                obj.put("score", p.getScore());
                jsonArray.put(obj);
            }
        } catch (JSONException e){
            e.printStackTrace();
        }

        editor.putString(KEY_SCORES, jsonArray.toString());
        editor.apply();
    }

    //load from SharedPreferences
    private static void loadScores(Context context){
        players.clear();
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_SCORES, null);

        if (json != null){
            try {
                JSONArray jsonArray = new JSONArray(json);
                for (int i = 0; i < jsonArray.length(); i++){
                    JSONObject obj = jsonArray.getJSONObject(i);
                    String name = obj.getString("name");
                    int score = obj.getInt("score");
                    players.add(new Player(name, score));
                }
            } catch (JSONException e){
                e.printStackTrace();
            }
        }
    }
}
