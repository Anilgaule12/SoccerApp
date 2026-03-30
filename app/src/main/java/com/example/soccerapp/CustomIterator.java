package com.example.soccerapp;
import java.util.List;

interface CustomIterator<T> {
    boolean hasNext();
    T next();
}

class TeamIterator implements CustomIterator<Team> {
    private List<Team> teams;
    private int position = 0;
    public TeamIterator(List<Team> teams) { this.teams = teams; }
    @Override public boolean hasNext() { return position < teams.size(); }
    @Override public Team next() { return teams.get(position++); }
}