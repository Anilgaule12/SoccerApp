package com.example.soccerapp;

class Team implements SoccerEntity {
    String name, country, league;
    public Team(String name, String country, String league) {
        this.name = name; this.country = country; this.league = league;
    }
    @Override public String getId() { return name; }
    @Override public String getName() { return name; }
}

class Player implements SoccerEntity {
    String name, team;
    public Player(String name, String team) { this.name = name; this.team = team; }
    @Override public String getId() { return name; }
    @Override public String getName() { return name; }
}

class Match implements SoccerEntity {
    String homeTeam, awayTeam, score;
    public Match(String h, String a, String s) { homeTeam = h; awayTeam = a; score = s; }
    @Override public String getId() { return homeTeam + " vs " + awayTeam; }
    @Override public String getName() { return getId(); }
}