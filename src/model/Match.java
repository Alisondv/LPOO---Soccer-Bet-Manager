package model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Match {
    private String homeTeam;
    private String awayTeam;
    private LocalDateTime dateTime;
    private int realGoalA;
    private int realGoalB;
    private boolean finished;

    // List to store clubs, limited to 8 per championship
    private static List<String> registeredClubs = new ArrayList<>();

    public Match(String homeTeam, String awayTeam, LocalDateTime dateTime) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.dateTime = dateTime;
        this.finished = false;
    }

    // Rule: Bets allowed only up to 20 minutes before the match
    public boolean canPlaceBet() {
        LocalDateTime now = LocalDateTime.now();
        long minutesUntilMatch = ChronoUnit.MINUTES.between(now, dateTime);
        return minutesUntilMatch >= 20;
    }

    // Rule: Register real results (Admin only)
    public void finishMatch(int goalA, int goalB) {
        this.realGoalA = goalA;
        this.realGoalB = goalB;
        this.finished = true;
    }

    // Getters and Setters
    public String getMatchInfo() {
        return homeTeam + " vs " + awayTeam + " at " + dateTime.toString();
    }

    public boolean isFinished() { return finished; }
    public int getRealGoalA() { return realGoalA; }
    public int getRealGoalB() { return realGoalB; }
}