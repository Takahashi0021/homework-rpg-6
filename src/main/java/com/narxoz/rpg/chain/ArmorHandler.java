package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public class ArmorHandler extends DefenseHandler {
    private double armorReduction;

    public ArmorHandler(double armorReduction) {
        super("Armor");
        this.armorReduction = armorReduction;
    }

    public int handleDamage(ArenaFighter fighter, int damage) {
        int reducedDamage = (int)(damage * (1 - armorReduction));
        int mitigated = damage - reducedDamage;
        System.out.println("  ⚔️ Armor reduced damage by " + mitigated + " (" +
                (int)(armorReduction * 100) + "% reduction)");
        System.out.println("  Damage after armor: " + reducedDamage);
        return handleNext(fighter, reducedDamage);
    }
}