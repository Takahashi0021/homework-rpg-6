package com.narxoz.rpg.arena;

public interface Fighter {
    String getName();
    int getHealth();
    int getMaxHealth();
    void takeDamage(int damage);
    void heal(int amount);
    boolean isAlive();
    void displayStats();
}