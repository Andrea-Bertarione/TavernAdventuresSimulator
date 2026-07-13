package com.berta.game.contracts.quests;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.enums.QuestDifficulty;

import java.util.UUID;

public interface IQuest {
    UUID getID();
    QuestDifficulty getDifficulty();
    IQuestReward getReward();
    AdventureRank getQuestRank();
}
