package com.berta.game.contracts.quests;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.enums.QuestDifficulty;
import com.berta.game.contracts.npcs.IAdventurer;
import com.berta.game.contracts.npcs.IParty;

import java.util.UUID;

public interface IQuest {
    UUID getID();
    QuestDifficulty getDifficulty();
    IQuestReward getReward();
    AdventureRank getQuestRank();

    void depart(IParty party);
    void depart(IAdventurer adventurer);
}
