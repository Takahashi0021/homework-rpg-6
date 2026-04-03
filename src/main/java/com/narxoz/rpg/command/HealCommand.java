package com.narxoz.rpg.command;

import com.narxoz.rpg.arena.Fighter;

public class HealCommand implements ActionCommand {
    private Fighter target;
    private int healAmount;
    private int previousHealth;

    public HealCommand(Fighter target, int healAmount) {
        this.target = target;
        this.healAmount = healAmount;
    }

    public void execute() {
        previousHealth = target.getHealth();
        target.heal(healAmount);
        System.out.println("💚 " + target.getName() + " heals for " + healAmount + " health!");
    }

    public void undo() {
        int newHealth = target.getHealth();
        int actualHeal = newHealth - previousHealth;
        if (actualHeal > 0) {
            target.takeDamage(actualHeal);
            System.out.println("↩️ Undo: " + target.getName() + " loses " + actualHeal + " health");
        }
    }

    public String getDescription() {
        return "Heal: " + target.getName() + " (+" + healAmount + " HP)";
    }
}