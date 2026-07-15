package com.berta.game.core.tavern;

import com.berta.game.contracts.npcs.IAdventurer;
import com.berta.game.contracts.npcs.IParty;
import com.berta.game.core.character.Party;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TavernTable {
    private static final int MAXIMUM_CAPACITY = 4;

    private final List<IAdventurer> sittingAdventurers = new ArrayList<>(MAXIMUM_CAPACITY);

    private IParty currentParty = null;
    private int released = 0;
    private int generation = 0;

    public synchronized Optional<IParty> sit(IAdventurer adventurer) throws InterruptedException {
        int myGeneration = generation;

        while (sittingAdventurers.size() == MAXIMUM_CAPACITY && myGeneration == generation) {
            wait();
        }

        myGeneration = generation;
        sittingAdventurers.add(adventurer);

        if (sittingAdventurers.size() == MAXIMUM_CAPACITY) {
            currentParty = Party.of(new ArrayList<>(sittingAdventurers));
            released = 0;
            generation++;
            notifyAll();
        } else {
            while (myGeneration == generation) {
                wait();
            }
        }

        IParty result = currentParty;
        released++;

        if (released == MAXIMUM_CAPACITY) {
            sittingAdventurers.clear();
            currentParty = null;
            notifyAll();
        }

        return Optional.of(result);
    }
}