package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public class BlockHandler extends DefenseHandler {
    private int blockAmount;

    public BlockHandler(int blockAmount) {
        super("Block");
        this.blockAmount = blockAmount;
    }

    public int handleDamage(ArenaFighter fighter, int damage) {
        if (damage > blockAmount) {
            int reducedDamage = damage - blockAmount;
            System.out.println("  🛡️ " + fighter.getName() + " blocked " + blockAmount + " damage!");
            System.out.println("  Remaining damage: " + reducedDamage);
            return handleNext(fighter, reducedDamage);
        } else {
            System.out.println("  🛡️ " + fighter.getName() + " blocked ALL damage!");
            return 0;
        }
    }
}