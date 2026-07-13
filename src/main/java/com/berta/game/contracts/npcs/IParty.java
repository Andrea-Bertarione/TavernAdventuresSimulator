package com.berta.game.contracts.npcs;

import com.berta.game.contracts.enums.AdventureRank;

import java.util.List;

public interface IParty {
    List<IAdventurer> getMembers();
    int getAverageLevel();
    AdventureRank getPartyRank();
}
