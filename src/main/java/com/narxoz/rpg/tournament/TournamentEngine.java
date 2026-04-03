package com.narxoz.rpg.tournament;

import com.narxoz.rpg.arena.*;
import com.narxoz.rpg.command.*;
import com.narxoz.rpg.chain.*;

public class TournamentEngine {
    private ArenaFighter hero;
    private ArenaOpponent opponent;
    private ActionQueue actionQueue;
    private TournamentResult result;
    private int round;

    public TournamentEngine(ArenaFighter hero, ArenaOpponent opponent) {
        this.hero = hero;
        this.opponent = opponent;
        this.actionQueue = new ActionQueue();
        this.result = new TournamentResult();
        this.round = 0;
        setupDefenseChain();
    }

    private void setupDefenseChain() {
        DodgeHandler dodge = new DodgeHandler(0.3);
        BlockHandler block = new BlockHandler(5);
        ArmorHandler armor = new ArmorHandler(0.2);
        HpHandler hp = new HpHandler();

        dodge.setNext(block);
        block.setNext(armor);
        armor.setNext(hp);

        hero.setDefenseChain(dodge);
    }

    public TournamentResult startTournament() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("🏆 GRAND ARENA TOURNAMENT BEGINS! 🏆");
        System.out.println("═".repeat(50));
        System.out.println("Hero: " + hero.getName());
        System.out.println("Opponent: " + opponent.getName());
        System.out.println("═".repeat(50));

        while (hero.isAlive() && opponent.isAlive()) {
            round++;
            System.out.println("\n📢 ROUND " + round);
            System.out.println("─".repeat(40));

            executeRound();
        }

        result.setRoundsPlayed(round);
        result.setCompleted(true);

        if (!hero.isAlive()) {
            result.setWinnerName(opponent.getName());
            System.out.println("\n💀 " + opponent.getName() + " WINS THE TOURNAMENT! 💀");
        } else {
            result.setWinnerName(hero.getName());
            System.out.println("\n🏆 " + hero.getName() + " WINS THE TOURNAMENT! 🏆");
            hero.addGold(opponent.getReward());
            System.out.println("💰 +" + opponent.getReward() + " gold!");
        }

        result.display();
        return result;
    }

    private void executeRound() {
        actionQueue.clearQueue();

        AttackCommand attackCmd = new AttackCommand(hero, opponent, hero.attack());
        actionQueue.addCommand(attackCmd);
        result.addDamage(hero.attack());

        if (hero.getHealth() < hero.getMaxHealth() * 0.5) {
            HealCommand healCmd = new HealCommand(hero, 20);
            actionQueue.addCommand(healCmd);
            result.addHealing(20);
        }

        DefendCommand defendCmd = new DefendCommand(hero, 3);
        actionQueue.addCommand(defendCmd);

        actionQueue.showQueue();
        actionQueue.executeAll();

        if (opponent.isAlive()) {
            System.out.println("\n👾 " + opponent.getName() + " counterattacks!");
            hero.takeDamage(opponent.getDamage());
        }

        System.out.println("\n📊 Round Summary:");
        System.out.println("   Hero HP: " + hero.getHealth() + "/" + hero.getMaxHealth());
        System.out.println("   Opponent HP: " + opponent.getHealth());
    }

    public void demonstrateUndo() {
        System.out.println("\n" + "🔄".repeat(20));
        System.out.println("     UNDO DEMONSTRATION");
        System.out.println("🔄".repeat(20));

        hero.reset();
        opponent.reset();
        actionQueue = new ActionQueue();
        round = 0;

        System.out.println("\n📋 Creating action queue...");
        AttackCommand attack1 = new AttackCommand(hero, opponent, 15);
        HealCommand heal = new HealCommand(hero, 30);
        AttackCommand attack2 = new AttackCommand(hero, opponent, 20);

        actionQueue.addCommand(attack1);
        actionQueue.addCommand(heal);
        actionQueue.addCommand(attack2);

        System.out.println("\nBefore execution:");
        hero.displayStats();
        opponent.display();

        actionQueue.executeAll();

        System.out.println("\nAfter execution:");
        hero.displayStats();
        opponent.display();

        actionQueue.undoLast();

        System.out.println("\nAfter undo:");
        hero.displayStats();
        opponent.display();
    }
}