package com.sst.lld.player;

import com.sst.lld.dice.DiceSet;

import java.util.Scanner;

public class HumanPlayer extends Player {
    public HumanPlayer(String id, String name) {
        super(id, name);
    }

    @Override
    public int takeTurn(DiceSet diceSet) {
        System.out.println();
        System.out.print(this.getName() + ", press Enter to roll dice... ");
        new Scanner(System.in).nextLine();

        int roll = diceSet.roll();
        System.out.println(this.getName() + " rolled: " + roll);

        return roll;
    }
}
