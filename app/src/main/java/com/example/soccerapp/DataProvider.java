package com.example.soccerapp;
import java.util.*;

public class DataProvider {
    public static List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("FC Barcelona", "Spain", "La Liga"));
        teams.add(new Team("Juventus", "Italy", "Serie A"));
        return teams;
    }

    public static List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("Lionel Messi", "FC Barcelona"));
        players.add(new Player("Cristiano Ronaldo", "Juventus"));
        return players;
    }
}