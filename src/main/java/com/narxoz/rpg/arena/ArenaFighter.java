package com.narxoz.rpg.arena;

import com.narxoz.rpg.chain.DefenseHandler;

public class ArenaFighter implements Fighter {
    private String name;
    private int health;
    private int maxHealth;
    private int baseDamage;
    private int defense;
    private DefenseHandler defenseChain;
    private int gold;

    public ArenaFighter(String name, int health, int baseDamage) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.baseDamage = baseDamage;
        this.defense = 0;
        this.gold = 0;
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

    public int getBaseDamage() {
        return baseDamage;
    }

    public int getDefense() {
        return defense;
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {
        this.gold += amount;
        System.out.println("💰 +" + amount + " gold! Total: " + gold);
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setDefenseChain(DefenseHandler chain) {
        this.defenseChain = chain;
    }

    public void takeDamage(int damage) {
        int finalDamage = damage;
        if (defenseChain != null) {
            System.out.println("\n🛡️ DEFENSE CHAIN ACTIVATED for " + name + ":");
            finalDamage = defenseChain.handleDamage(this, damage);
        }
        health = Math.max(0, health - finalDamage);
        System.out.println("📊 " + name + " HP: " + health + "/" + maxHealth);
    }

    public void heal(int amount) {
        int oldHealth = health;
        health = Math.min(maxHealth, health + amount);
        int actualHeal = health - oldHealth;
        if (actualHeal > 0) {
            System.out.println("💚 " + name + " healed for " + actualHeal + " HP!");
        }
    }

    public int attack() {
        return baseDamage + defense;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void displayStats() {
        System.out.println("╔════════════════════════════════╗");
        System.out.println("║        FIGHTER STATS           ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.printf("║ %-30s ║\n", "Name: " + name);
        System.out.printf("║ %-30s ║\n", "Health: " + health + "/" + maxHealth);
        System.out.printf("║ %-30s ║\n", "Damage: " + (baseDamage + defense));
        System.out.printf("║ %-30s ║\n", "Defense: " + defense);
        System.out.printf("║ %-30s ║\n", "Gold: " + gold);
        System.out.println("╚════════════════════════════════╝");
    }

    public void reset() {
        health = maxHealth;
        defense = 0;
    }
}