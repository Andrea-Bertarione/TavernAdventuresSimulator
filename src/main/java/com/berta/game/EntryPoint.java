package com.berta.game;

import com.berta.game.core.Tavern;

public class EntryPoint {
    void main(String[] args) {
        long millis = System.currentTimeMillis();

        System.out.println("Starting tavern with seed: " + millis);

        Tavern tavern = new Tavern(millis);
    }
}
