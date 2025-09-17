package com.example.whackamolegame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class LeaderboardAdapter extends ArrayAdapter<Player> {
    private final int[] avatarResources;
    private final Random random;

    public LeaderboardAdapter(Context context, ArrayList<Player> players){
        super(context, 0, players);
        this.avatarResources = new int[]{
                R.drawable.img_grey_mole,
                R.drawable.img_blue_mole,
                R.drawable.img_orange_mole,
                R.drawable.img_green_mole,
                R.drawable.img_purple_mole,
                R.drawable.img_pink_mole
        };
        this.random = new Random();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent){
        Player player = getItem(position);

        if(convertView == null){
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_score, parent, false);
        }

        ImageView imgAvatar = convertView.findViewById(R.id.imgAvatar);
        TextView playerInfo = convertView.findViewById(R.id.playerInfo);

        //Set random avatar
        int randomIndex = random.nextInt(avatarResources.length);
        imgAvatar.setImageResource(avatarResources[randomIndex]);

        playerInfo.setText(player.getName() + " scored: " + player.getScore());

        return convertView;
    }
}
