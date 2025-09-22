package com.sst.lld;

import com.sst.lld.engine.GameSession; // Renamed from GameEngine
import com.sst.lld.player.BotPlayer;
import com.sst.lld.player.HumanPlayer;
import com.sst.lld.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🐍 Welcome to Snake & Ladder 🎲");
        System.out.println("=================================");

        // 1. Gather Game Configuration
        int n = askInt(scanner, "Enter board size (n for n*n board, 5-20): ", 5, 20);
        int playersCount = askInt(scanner, "Enter number of players (2-10): ", 2, 10);

        int maxDiceCount = 1 + playersCount / 6;
        int diceCount = maxDiceCount;
        if (diceCount == 1){
            System.out.println("Few number of players. Using 1 dice... ");
        }
        else {
            diceCount = askInt(scanner, "Enter number of dice to use (1-" + maxDiceCount + "): ", 1, maxDiceCount);
        }
        scanner.nextLine();

        List<Player> players = new ArrayList<>();
        System.out.println("\n--- Configure Players ---");
        for (int i = 1; i <= playersCount; i++) {
            char type = 'H';
            System.out.println("Enter type of player " + i + "(B for Bot, H for Human, Default is Human): ");
            String input = scanner.nextLine().trim();
            if (input.length() != 1 || !input.matches("[HB]")) {
                System.out.println("Incorrect input given, defaulting to Human");
            }
            else {
                type = input.charAt(0);
            }

            String name = "Player" + i;
            System.out.println("Enter name of the player (Default is "+name+"): :");
            input = scanner.nextLine().trim();
            if (input.length() != 1) {
                System.out.println("Incorrect input given, defaulting to "+name);
            }
            else {
                name = input;
            }

            Player p = (type == 'B') ? new BotPlayer("B" + i, name) : new HumanPlayer("P" + i, name);
            players.add(p);
        }

        try {
            GameSession game = new GameSession.Builder()
                    .withBoardSize(n)
                    .withDice(diceCount)
                    .withPlayers(players)
                    .build();

            game.start();
        } catch (IllegalStateException e) {
            System.err.println("Error creating game: " + e.getMessage());
        } finally {
            System.out.println("\nThanks for playing Snake & Ladder!");
            scanner.close();
        }
    }

    private static int askInt(Scanner scanner, String prompt, int min, int max) {
        int val;
        while (true) {
            System.out.print(prompt);
            try {
                val = Integer.parseInt(scanner.next());
                if (val >= min && val <= max) {
                    break;
                } else {
                    System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        return val;
    }
}