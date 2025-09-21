package com.example.whackamolegame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class LeaderboardAdapter extends ArrayAdapter<Player> {
    public LeaderboardAdapter(Context context, ArrayList<Player> players) {
        super(context, 0, players);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Player player = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_score, parent, false);
        }

        ImageView imgAvatar = convertView.findViewById(R.id.playerAvatar);
        TextView playerInfo = convertView.findViewById(R.id.playerInfo);

        // Set the player's avatar and info
        imgAvatar.setImageDrawable(player.getPlayerAvatar());
        playerInfo.setText(player.getPlayerName() + " - Score: " + player.getPlayerScore());

        return convertView;
    }
}
