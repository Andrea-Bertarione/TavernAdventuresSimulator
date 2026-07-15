package com.berta.game.contracts.npcs;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.quests.IQuest;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public interface IParty {
    List<IAdventurer> getMembers();
    int getAverageLevel();
    AdventureRank getPartyRank();

    void addMember(IAdventurer adventurer);

    IAdventurer getLeader();
    boolean isLeader(IAdventurer adventurer);

    Optional<IQuest> getCurrentQuest();
    boolean isQuestRunning();
    boolean isDisbanded();

    void startQuest(IQuest quest);
    void completeQuest(Random random);
}