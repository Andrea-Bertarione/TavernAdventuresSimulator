package com.berta.game.core;

import com.berta.game.core.tavern.QuestBoard;
import com.berta.game.core.tavern.TavernTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Tavern {
    private static final int QUEST_BOARDS_NUMBER = 3;
    private static final int TAVERN_TABLES_NUMBER = 6;

    private final Random random;

    private final List<QuestBoard> questBoards = new ArrayList<>(QUEST_BOARDS_NUMBER);
    private final List<TavernTable> tavernTables = new ArrayList<>(TAVERN_TABLES_NUMBER);

    public Tavern(long seed) {
        random = new Random(seed);

        for (int i = 0; i < QUEST_BOARDS_NUMBER; i++) {
            questBoards.add(new QuestBoard(random.nextLong()));
        }

        System.out.println("Created " + QUEST_BOARDS_NUMBER + " quest boards");

        for (int i = 0; i < TAVERN_TABLES_NUMBER; i++) {
            tavernTables.add(new TavernTable());
        }

        System.out.println("Created " + TAVERN_TABLES_NUMBER + " tavern tables");
    }

    public QuestBoard getRandomQuestBoard() {
        return questBoards.get(random.nextInt(QUEST_BOARDS_NUMBER));
    }

    public TavernTable getRandomTable() {
        return tavernTables.get(random.nextInt(TAVERN_TABLES_NUMBER));
    }

    public Random getRandom() { return random; }
}
