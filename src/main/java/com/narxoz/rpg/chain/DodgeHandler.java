package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public class DodgeHandler extends DefenseHandler {
    private double dodgeChance;

    public DodgeHandler(double dodgeChance) {
        super("Dodge");
        this.dodgeChance = dodgeChance;
    }

    public int handleDamage(ArenaFighter fighter, int damage) {
        if (Math.random() < dodgeChance) {
            System.out.println("  ✨ " + fighter.getName() + " DODGED the attack! ✨");
            return 0;
        }
        System.out.println("  ❌ Dodge failed!");
        return handleNext(fighter, damage);
    }
}