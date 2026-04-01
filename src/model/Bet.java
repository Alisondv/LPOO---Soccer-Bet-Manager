package model;

public class Bet {
    private int goalTeamA;
    private int goalTeamB;

    // Constructor (POO requirement) [cite: 6, 57]
    public Bet(int goalsA, int goalsB) {
        this.goalTeamA = goalsA;
        this.goalTeamB = goalsB;
    }

    public int calculatePoints(int realA, int realB) {
        // 1. Exact score: 10 points
        if (goalTeamA == realA && goalTeamB == realB) {
            return 10;
        }

        // 2. Just the result (Winner or Draw): 5 points
        boolean predictedWinA = goalTeamA > goalTeamB;
        boolean realWinA = realA > realB;

        boolean predictedWinB = goalTeamA < goalTeamB;
        boolean realWinB = realA < realB;

        boolean predictedDraw = goalTeamA == goalTeamB;
        boolean realDraw = realA == realB;

        if ((predictedWinA && realWinA) ||
                (predictedWinB && realWinB) ||
                (predictedDraw && realDraw)) {
            return 5;
        }

        return 0; // No points [cite: 29]
    }

    // Getters (Encapsulation requirement) [cite: 6, 57]
    public int getGoalTeamA() { return goalTeamA; }
    public int getGoalTeamB() { return goalTeamB; }
}