package com.berta.game.core.tavern;

import com.berta.game.contracts.quests.IQuest;
import com.berta.game.core.quests.QuestGenerator;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class QuestBoard {
    private static final int QUEST_CAPACITY = 10;

    private final Random random;
    private final Queue<IQuest> questQueue;
    private boolean closed;

    public QuestBoard(long seed) {
        this.random = new Random(seed);
        this.questQueue = new LinkedList<>();
        this.closed = false;
    }

    public synchronized void shutdown() {
        closed = true;
        notifyAll();
    }

    public synchronized boolean isClosed() {
        return closed;
    }

    public synchronized void generateNewQuest() throws InterruptedException {
        while (questQueue.size() == QUEST_CAPACITY && !closed) {
            System.out.printf(
                    "[QUEST BOARD][%s] FULL size=%d, producer waiting%n",
                    Thread.currentThread().getName(),
                    questQueue.size()
            );
            wait();
        }

        if (closed) {
            System.out.printf(
                    "[QUEST BOARD][%s] CLOSED, producer stops%n",
                    Thread.currentThread().getName()
            );
            return;
        }

        IQuest quest = QuestGenerator.generateQuest(random.nextLong());
        questQueue.add(quest);

        System.out.printf(
                "[QUEST BOARD][%s] PRODUCED id=%s diff=%s rank=%s size=%d/%d%n",
                Thread.currentThread().getName(),
                quest.getID(),
                quest.getDifficulty(),
                quest.getQuestRank(),
                questQueue.size(),
                QUEST_CAPACITY
        );

        notifyAll();
    }

    public synchronized IQuest acceptQuest() throws InterruptedException {
        while (questQueue.isEmpty() && !closed) {
            System.out.printf(
                    "[QUEST BOARD][%s] EMPTY size=%d, consumer waiting%n",
                    Thread.currentThread().getName(),
                    questQueue.size()
            );
            wait();
        }

        if (questQueue.isEmpty() && closed) {
            System.out.printf(
                    "[QUEST BOARD][%s] CLOSED and empty, consumer stops%n",
                    Thread.currentThread().getName()
            );
            return null;
        }

        IQuest quest = questQueue.poll();

        System.out.printf(
                "[QUEST BOARD][%s] CONSUMED id=%s diff=%s rank=%s size=%d/%d%n",
                Thread.currentThread().getName(),
                quest.getID(),
                quest.getDifficulty(),
                quest.getQuestRank(),
                questQueue.size(),
                QUEST_CAPACITY
        );

        notifyAll();
        return quest;
    }
}