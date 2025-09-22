package com.sst.lld.board;
import com.sst.lld.player.Player;

import java.util.*;

public class Board {
    private static Board instance;
    private final int size;
    private final int lastCell;
    private final Map<Integer, IBoardEntity> boardEntityMap = new HashMap<>();
    private final Random rand = new Random();

    private Board(int n) {
        this.size = n;
        this.lastCell = n*n;
        generateEntity();
    }

    public static Board getInstance(int n, List<Player> players) {
        if (instance == null) {
            synchronized (Board.class) {
                if (instance == null) {
                    instance = new Board(n);
                }
            }
        }
        return instance;
    }

    private void generateEntity() {
        int total = rand.nextInt(size) + 1;
        for (int i = 0; i < total; i++) {
            int start = rand.nextInt(lastCell - 1) + 1;
            int end = rand.nextInt(lastCell - 1) + 1;
            if (start == end || boardEntityMap.containsKey(start)) continue;
            IBoardEntity jump = (start > end) ? new Snake(start, end) : new Ladder(start, end);
            boardEntityMap.put(jump.from(), jump);
        }
    }

    public int movePlayer(Player player, int roll) {
        int pos = player.getPosition() + roll;
        if (pos > lastCell) pos = lastCell;

        IBoardEntity j = boardEntityMap.get(pos);
        if (j != null) {
            System.out.println(j.getMessage());
            pos = j.to();
        }

        player.setPosition(pos);
        return pos;
    }

    public void printBoard(List<Player> players) {
        System.out.println("\n--- Board ---");
        for (int r = size; r >= 1; r--) {
            for (int c = 1; c <= size; c++) {
                int cell = (r % 2 == 0)
                        ? (r - 1) * size + (size - c + 1)
                        : (r - 1) * size + c;

                StringBuilder sb = new StringBuilder(String.format("%3d", cell));

                IBoardEntity j = boardEntityMap.get(cell);
                if (j != null) sb.append(j instanceof Snake ? "S→" : "L→").append(j.to());

                List<String> occupants = new ArrayList<>();
                for (Player p : players) if (p.getPosition() == cell) occupants.add(p.getId());
                if (!occupants.isEmpty()) sb.append(occupants);

                System.out.print(String.format("%-12s", sb));
            }
            System.out.println();
        }
        List<String> notStartedPlayers = new ArrayList<>();
        for (Player p : players) if (p.getPosition() == 0) notStartedPlayers.add(p.getId());
        if (!notStartedPlayers.isEmpty()) System.out.println(notStartedPlayers);
        System.out.println("-------------\n");
    }

    public int getLastCell() { return lastCell; }
}