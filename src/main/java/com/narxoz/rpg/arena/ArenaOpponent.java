package com.narxoz.rpg.arena;

public class ArenaOpponent implements Fighter {
    private String name;
    private int health;
    private int maxHealth;
    private int damage;
    private int reward;

    public ArenaOpponent(String name, int health, int damage, int reward) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
        this.reward = reward;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getDamage() {
        return damage;
    }

    public int getReward() {
        return reward;
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
        System.out.println("  " + name + " took " + damage + " damage! HP: " + health);
    }

    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount);
        System.out.println("  " + name + " healed for " + amount + " HP!");
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void reset() {
        health = maxHealth;
    }

    public void displayStats() {
        System.out.println("╔════════════════════════════════╗");
        System.out.println("║       OPPONENT STATS          ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.printf("║ %-30s ║\n", "Name: " + name);
        System.out.printf("║ %-30s ║\n", "Health: " + health + "/" + maxHealth);
        System.out.printf("║ %-30s ║\n", "Damage: " + damage);
        System.out.printf("║ %-30s ║\n", "Reward: " + reward);
        System.out.println("╚════════════════════════════════╝");
    }

    // Добавьте этот метод
    public void display() {
        System.out.printf("%s [HP: %d/%d, DMG: %d, Reward: %d]\n",
                name, health, maxHealth, damage, reward);
    }
}