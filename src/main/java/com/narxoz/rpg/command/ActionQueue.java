package com.narxoz.rpg.command;

import java.util.*;

public class ActionQueue {
    private Queue<ActionCommand> commandQueue;
    private Stack<ActionCommand> commandHistory;

    public ActionQueue() {
        this.commandQueue = new LinkedList<>();
        this.commandHistory = new Stack<>();
    }

    public void addCommand(ActionCommand command) {
        commandQueue.add(command);
        System.out.println("📋 Added to queue: " + command.getDescription());
    }

    public void executeAll() {
        System.out.println("\n▶️ EXECUTING ALL ACTIONS:");
        System.out.println("─".repeat(40));
        while (!commandQueue.isEmpty()) {
            ActionCommand command = commandQueue.poll();
            command.execute();
            commandHistory.push(command);
        }
        System.out.println("─".repeat(40));
    }

    public void undoLast() {
        if (!commandHistory.isEmpty()) {
            ActionCommand lastCommand = commandHistory.pop();
            System.out.println("\n↩️ UNDO LAST ACTION:");
            lastCommand.undo();
        } else {
            System.out.println("❌ No actions to undo!");
        }
    }

    public void undoAll() {
        System.out.println("\n↩️ UNDO ALL ACTIONS:");
        while (!commandHistory.isEmpty()) {
            ActionCommand command = commandHistory.pop();
            command.undo();
        }
    }

    public int getQueueSize() {
        return commandQueue.size();
    }

    public int getHistorySize() {
        return commandHistory.size();
    }

    public void clearQueue() {
        commandQueue.clear();
        System.out.println("🧹 Action queue cleared");
    }

    public void showQueue() {
        System.out.println("\n📋 Current Queue:");
        if (commandQueue.isEmpty()) {
            System.out.println("   Queue is empty");
        } else {
            int i = 1;
            for (ActionCommand cmd : commandQueue) {
                System.out.println("   " + i + ". " + cmd.getDescription());
                i++;
            }
        }
    }

    public void showHistory() {
        System.out.println("\n📜 Command History:");
        if (commandHistory.isEmpty()) {
            System.out.println("   History is empty");
        } else {
            for (int i = 0; i < commandHistory.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + commandHistory.get(i).getDescription());
            }
        }
    }
}