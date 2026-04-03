package com.narxoz.rpg.chain;

import com.narxoz.rpg.arena.ArenaFighter;

public abstract class DefenseHandler {
    protected DefenseHandler nextHandler;
    protected String handlerName;

    public DefenseHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    public void setNext(DefenseHandler next) {
        this.nextHandler = next;
    }

    public abstract int handleDamage(ArenaFighter fighter, int damage);

    protected int handleNext(ArenaFighter fighter, int remainingDamage) {
        if (nextHandler != null) {
            return nextHandler.handleDamage(fighter, remainingDamage);
        }
        return remainingDamage;
    }
}