package com.example.whackamole;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Singleton Leaderboard, store max 5 highest score players
 */
public class Leaderboard {
    private static Leaderboard instance;
    private ArrayList<Player> leaderboardArray;
    private final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboardArray = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if(instance == null){
            instance = new Leaderboard();
        }
        return instance;
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboardArray.add(newPlayer);
        Collections.sort(leaderboardArray, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.getPlayerScore(), p1.getPlayerScore());
            }
        });
        while(leaderboardArray.size()>MAX_LEADERBOARD_SIZE){
            leaderboardArray.remove(leaderboardArray.size()-1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboardArray;
    }
}
