package com.sst.lld.dice;

import java.util.Random;

public class DiceSet {
    private final int diceCount;
    private static final int FACES = 6;
    private final Random rand = new Random();

    public DiceSet(int count) {
        this.diceCount = count;
    }

    private int rollOne(){
        return  rand.nextInt(FACES)+1;
    }

    public int roll() {
        int result = 0;
        for (int i = 0; i < this.diceCount; i++) {
            result += this.rollOne();
        }
        return result;
    }
}