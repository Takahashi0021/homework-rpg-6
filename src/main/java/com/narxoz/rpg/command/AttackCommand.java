package com.narxoz.rpg.command;

import com.narxoz.rpg.arena.Fighter;

public class AttackCommand implements ActionCommand {
    private Fighter attacker;
    private Fighter target;
    private int damage;
    private int previousHealth;

    public AttackCommand(Fighter attacker, Fighter target, int damage) {
        this.attacker = attacker;
        this.target = target;
        this.damage = damage;
    }

    public void execute() {
        previousHealth = target.getHealth();
        target.takeDamage(damage);
        System.out.println("⚔️ " + attacker.getName() + " attacks " + target.getName() +
                " for " + damage + " damage!");
    }

    public void undo() {
        int healedAmount = target.getHealth() - previousHealth;
        if (healedAmount < 0) {
            target.heal(-healedAmount);
            System.out.println("↩️ Undo: " + target.getName() + " restored " + (-healedAmount) + " health");
        }
    }

    public String getDescription() {
        return "Attack: " + attacker.getName() + " -> " + target.getName() + " (" + damage + " dmg)";
    }
}