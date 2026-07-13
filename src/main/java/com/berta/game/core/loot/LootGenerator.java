package com.berta.game.core.loot;

import com.berta.game.contracts.items.IItem;
import com.berta.game.contracts.quests.IQuest;
import com.berta.game.contracts.quests.IQuestReward;

import java.util.List;
import java.util.Random;

public class LootGenerator {
    public static IQuestReward generateReward(long seed, IQuest quest) {
        Random innerRandom = new Random(seed);

        return new IQuestReward() {
            @Override
            public int getGold() {
                return (innerRandom.nextInt(10) * ((quest.getQuestRank().ordinal() + 1) * 4)) * (quest.getDifficulty().ordinal() + 1);
            }

            @Override
            public List<IItem> getLoot() {
                return List.of(); // Eventually add loot
            }
        };
    }
}
