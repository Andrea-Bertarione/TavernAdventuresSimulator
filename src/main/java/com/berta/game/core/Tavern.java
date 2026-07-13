package com.berta.game.core;

import com.berta.game.contracts.quests.IQuest;
import com.berta.game.core.quests.QuestGenerator;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Tavern {
    private static final int QUEST_CAPACITY = 10;
    private final Random random;
    private final Queue<IQuest> questBoard;

    public Tavern(long seed) {
        random = new Random(seed);
        questBoard = new LinkedList<>();
    }

    public synchronized void generateNewQuest() throws InterruptedException {
        while (questBoard.size() == QUEST_CAPACITY) {
            wait();
        }

        questBoard.add(QuestGenerator.generateQuest(random.nextLong()));
        notifyAll();
    }

    public synchronized IQuest acceptQuest() throws InterruptedException {
        while (questBoard.isEmpty()) {
            wait();
        }

        IQuest quest = questBoard.poll();
        notifyAll();
        return quest;
    }


}
