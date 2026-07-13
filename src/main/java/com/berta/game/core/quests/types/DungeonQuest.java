package com.berta.game.core.quests.types;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.enums.QuestDifficulty;
import com.berta.game.contracts.quests.IQuest;
import com.berta.game.contracts.quests.IQuestReward;
import com.berta.game.core.loot.LootGenerator;

import java.util.Random;
import java.util.UUID;

public class DungeonQuest implements IQuest {
    private final UUID id;
    private final QuestDifficulty questDifficulty;
    private final AdventureRank questRank;
    private final IQuestReward reward;

    public DungeonQuest() {
        this(System.currentTimeMillis());
    }

    public DungeonQuest(long seed) {
        Random generator = new Random(seed);

        id = new UUID(generator.nextLong(), generator.nextLong());
        questDifficulty = QuestDifficulty.values()[generator.nextInt(QuestDifficulty.values().length - 1)];
        questRank = AdventureRank.values()[generator.nextInt(AdventureRank.values().length - 1)];

        reward = LootGenerator.generateReward(generator.nextLong(), this);
    }

    @Override
    public UUID getID() {
        return id;
    }

    @Override
    public QuestDifficulty getDifficulty() {
        return questDifficulty;
    }

    @Override
    public IQuestReward getReward() {
        return reward;
    }

    @Override
    public AdventureRank getQuestRank() {
        return questRank;
    }
}
