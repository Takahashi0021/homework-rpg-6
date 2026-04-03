package com.narxoz.rpg;

import com.narxoz.rpg.arena.*;
import com.narxoz.rpg.tournament.TournamentEngine;
import com.narxoz.rpg.command.ActionQueue;
import com.narxoz.rpg.command.AttackCommand;
import com.narxoz.rpg.command.HealCommand;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n" + "🌟".repeat(25));
        System.out.println("   RPG GRAND ARENA TOURNAMENT");
        System.out.println("   Chain of Responsibility + Command Patterns");
        System.out.println("🌟".repeat(25));

        demonstrateCommandPattern();
        demonstrateChainOfResponsibility();
        demonstrateTournament();
    }

    private static void demonstrateCommandPattern() {
        System.out.println("\n" + "📋".repeat(20));
        System.out.println("     COMMAND PATTERN DEMO");
        System.out.println("📋".repeat(20));

        ArenaFighter hero = new ArenaFighter("Warrior", 100, 15);
        ArenaOpponent dummy = new ArenaOpponent("Training Dummy", 100, 0, 0);

        ActionQueue queue = new ActionQueue();

        AttackCommand attack1 = new AttackCommand(hero, dummy, 20);
        AttackCommand attack2 = new AttackCommand(hero, dummy, 25);
        HealCommand heal = new HealCommand(hero, 30);

        queue.addCommand(attack1);
        queue.addCommand(attack2);
        queue.addCommand(heal);

        queue.executeAll();

        System.out.println("\n📊 Final Stats:");
        hero.displayStats();
        dummy.displayStats();

        queue.undoLast();

        System.out.println("\n📊 After Undo:");
        hero.displayStats();

        System.out.println("\n✅ Command Pattern Demo Complete!");
    }

    private static void demonstrateChainOfResponsibility() {
        System.out.println("\n" + "🛡️".repeat(20));
        System.out.println("     CHAIN OF RESPONSIBILITY DEMO");
        System.out.println("🛡️".repeat(20));

        ArenaFighter hero = new ArenaFighter("Paladin", 100, 10);

        System.out.println("\n" + hero.getName() + " takes 50 damage with defense chain:");
        hero.takeDamage(50);

        System.out.println("\n" + hero.getName() + " takes another 30 damage:");
        hero.takeDamage(30);

        System.out.println("\n✅ Chain of Responsibility Demo Complete!");
    }

    private static void demonstrateTournament() {
        System.out.println("\n" + "🏆".repeat(20));
        System.out.println("     FULL TOURNAMENT DEMO");
        System.out.println("🏆".repeat(20));

        ArenaFighter hero = new ArenaFighter("Aragorn", 120, 18);
        ArenaOpponent boss = new ArenaOpponent("Dark Champion", 80, 15, 500);

        TournamentEngine tournament = new TournamentEngine(hero, boss);
        tournament.startTournament();

        System.out.println("\n" + "🔄".repeat(20));
        System.out.println("     UNDO IN TOURNAMENT");
        System.out.println("🔄".repeat(20));

        tournament.demonstrateUndo();

        System.out.println("\n✅ All Patterns Demo Complete!");
    }
}