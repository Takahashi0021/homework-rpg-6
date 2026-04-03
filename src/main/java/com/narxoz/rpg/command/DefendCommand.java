package com.narxoz.rpg.command;

import com.narxoz.rpg.arena.ArenaFighter;

public class DefendCommand implements ActionCommand {
    private ArenaFighter defender;
    private int defenseBonus;
    private int previousDefense;

    public DefendCommand(ArenaFighter defender, int defenseBonus) {
        this.defender = defender;
        this.defenseBonus = defenseBonus;
    }

    public void execute() {
        previousDefense = defender.getDefense();
        defender.setDefense(previousDefense + defenseBonus);
        System.out.println("🛡️ " + defender.getName() + " defends! Defense +" + defenseBonus);
    }

    public void undo() {
        defender.setDefense(previousDefense);
        System.out.println("↩️ Undo: " + defender.getName() + " defense restored to " + previousDefense);
    }

    public String getDescription() {
        return "Defend: " + defender.getName() + " (+" + defenseBonus + " DEF)";
    }
}