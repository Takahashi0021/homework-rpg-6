package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public class HpHandler extends DefenseHandler {

    public HpHandler() {
        super("HP");
    }

    public int handleDamage(ArenaFighter fighter, int damage) {
        System.out.println("  💔 Final damage applied: " + damage);
        return damage;
    }
}