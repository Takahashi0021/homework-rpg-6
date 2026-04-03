package com.narxoz.rpg.arena;

public class TournamentResult {
    private String winnerName;
    private int roundsPlayed;
    private int totalDamageDealt;
    private int totalHealingDone;
    private boolean completed;

    public TournamentResult() {
        this.winnerName = "";
        this.roundsPlayed = 0;
        this.totalDamageDealt = 0;
        this.totalHealingDone = 0;
        this.completed = false;
    }

    public void setWinnerName(String winnerName) {
        this.winnerName = winnerName;
    }

    public void setRoundsPlayed(int roundsPlayed) {
        this.roundsPlayed = roundsPlayed;
    }

    public void addDamage(int damage) {
        this.totalDamageDealt += damage;
    }

    public void addHealing(int healing) {
        this.totalHealingDone += healing;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void display() {
        System.out.println("\n🏆 TOURNAMENT RESULTS 🏆");
        System.out.println("═".repeat(40));
        System.out.println("Winner: " + (completed ? winnerName : "No winner"));
        System.out.println("Rounds: " + roundsPlayed);
        System.out.println("Total Damage: " + totalDamageDealt);
        System.out.println("Total Healing: " + totalHealingDone);
        System.out.println("Status: " + (completed ? "COMPLETED ✓" : "INCOMPLETE ✗"));
        System.out.println("═".repeat(40));
    }
}