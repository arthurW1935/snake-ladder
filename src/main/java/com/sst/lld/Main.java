package com.sst.lld;

import com.sst.lld.engine.GameEngine;

public class Main {
    public static void main(String[] args) {
        GameEngine engine = GameEngine.getInstance();
        engine.start();
        System.out.println("Thanks for playing Snake & Ladder");
    }
}