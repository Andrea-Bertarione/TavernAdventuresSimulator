package com.berta.game;

import com.berta.game.core.Tavern;
import com.berta.game.core.character.Adventurer;
import com.berta.game.core.tavern.QuestBoard;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class EntryPoint {
    void main(String[] args) throws InterruptedException {
        long millis = System.currentTimeMillis();

        System.out.println("Starting tavern with seed: " + millis);

        Tavern tavern = new Tavern(millis);
        AtomicBoolean running = new AtomicBoolean(true);

        List<Adventurer> adventurers = new ArrayList<>();
        List<Thread> adventurerThreads = new ArrayList<>();

        Thread questGeneratorThread = Thread.ofPlatform().name("QuestGenerator").start(() -> {
            while (running.get() && !Thread.currentThread().isInterrupted()) {
                try {
                    Random random = tavern.getRandom();
                    QuestBoard board = tavern.getRandomQuestBoard();

                    board.generateNewQuest();

                    Thread.sleep(500 + random.nextInt(1000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

            System.out.println("[SHUTDOWN] Quest generator stopped.");
        });

        for (int i = 0; i < 20; i++) {
            Adventurer adventurer = new Adventurer(tavern, tavern.getRandom().nextLong());
            adventurers.add(adventurer);

            Thread t = Thread.ofVirtual().name("Virtual_" + i).start(adventurer);
            adventurerThreads.add(t);
        }

        while (running.get()) {
            Thread.sleep(1000);

            boolean allDead = adventurers.stream()
                    .noneMatch(Adventurer::isAdventurerAlive);

            if (allDead) {
                System.out.println("[SHUTDOWN] All adventurers are dead. Stopping simulation...");
                running.set(false);

                questGeneratorThread.interrupt();

                for (Thread t : adventurerThreads) {
                    t.interrupt();
                }
            }
        }

        questGeneratorThread.join();

        for (Thread t : adventurerThreads) {
            t.join();
        }

        System.out.println("[SHUTDOWN] Simulation terminated.");
    }
}