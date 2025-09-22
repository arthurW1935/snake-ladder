package com.sst.lld.engine;

import com.sst.lld.board.Board;
import com.sst.lld.dice.DiceSet;
import com.sst.lld.player.BotPlayer;
import com.sst.lld.player.HumanPlayer;
import com.sst.lld.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameSession {
    private final Scanner scanner = new Scanner(System.in);

    private final int boardSize;
    private final Board board;
    private final List<Player> players;
    private final DiceSet diceSet;

    private final List<Player> activePlayers;
    private final List<Player> finishedPlayers;

    private GameSession(int boardSize, Board board, List<Player> players, DiceSet diceSet) {
        this.boardSize = boardSize;
        this.board = board;
        this.players = players;
        this.diceSet = diceSet;
        this.activePlayers = new ArrayList<>(players);
        this.finishedPlayers = new ArrayList<>();
    }

    public void start() {
        int turn = 0;

        System.out.println("\n--- The Game Begins! ---");
        board.printBoard(players);

        while (activePlayers.size() > 1) {
            Player current = activePlayers.get(turn % activePlayers.size());

            System.out.println("=== Turn: " + (turn + 1) + " ===");
            System.out.println(current.getName() + "'s turn (Position: " + current.getPosition() + ")");

            int roll = handlePlayerTurn(current);
            int newPos = board.movePlayer(current, roll);

            System.out.println(current.getName() + " moved to position: " + newPos);
            board.printBoard(players);

            if (newPos == board.getLastCell()) {
                System.out.println("Congrats! " + current.getName() + " has finished the game!");
                finishedPlayers.add(current);
                activePlayers.remove(current);
            } else {
                turn++;
                Player nextPlayer = activePlayers.get(turn % activePlayers.size());
                pauseForNextTurn(nextPlayer);
            }
        }

        System.out.println("\n🏆====== Game Over! ======🏆");
        System.out.println("Final Rankings:");

        for (int i = 0; i < finishedPlayers.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + finishedPlayers.get(i).getName());
        }

        if (!activePlayers.isEmpty()) {
            System.out.println("  " + (finishedPlayers.size() + 1) + ". " + activePlayers.get(0).getName());
        }
    }

    private int handlePlayerTurn(Player current) {
        if (current instanceof HumanPlayer) {
            return handleHumanTurn((HumanPlayer) current, diceSet);
        } else if (current instanceof BotPlayer) {
            return handleBotTurn((BotPlayer) current, diceSet);
        } else {
            return current.takeTurn(diceSet);
        }
    }

    private int handleBotTurn(BotPlayer player, DiceSet diceSet) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException ignored) {}

        int roll = diceSet.roll();
        System.out.println(player.getName() + " (Bot) rolled: " + roll);

        return roll;
    }

    private int handleHumanTurn(HumanPlayer player, DiceSet diceSet) {

        System.out.println();
        System.out.print(player.getName() + ", press Enter to roll dice... ");

        waitForEnterKey();

        int roll = diceSet.roll();
        System.out.println(player.getName() + " rolled: " + roll);

        return roll;
    }

    private void waitForEnterKey() {
        try {
            while (true) {
                String input = scanner.nextLine();
                break;
            }
        } catch (Exception e) {
            System.out.println("Input error, continuing...");
        }
    }

    private void pauseForNextTurn(Player nextPlayer) {
        System.out.println("\nNext up: " + nextPlayer.getName() + "'s turn...");
        try {
            Thread.sleep(800);
        } catch (InterruptedException ignored) {}
    }

    public static class Builder {
        private int boardSize;
        private int numDice;
        private List<Player> players = new ArrayList<>();

        public Builder withBoardSize(int size) {
            this.boardSize = size;
            return this;
        }

        public Builder withDice(int count) {
            this.numDice = count;
            return this;
        }

        public Builder withPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public GameSession build() {
            if (this.players == null || this.players.isEmpty()) {
                throw new IllegalStateException("Cannot build a game with no players");
            }

            DiceSet diceSet = DiceSet.getInstance(this.numDice);
            Board board = Board.getInstance(this.boardSize, this.players);
            return new GameSession(boardSize, board, this.players, diceSet);
        }
    }
}