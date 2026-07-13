package com.berta.game.contracts.npcs;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.npcs.powers.IClass;

public interface IAdventurer {
    AdventureRank getRank();
    IClass getAdventurerClass();
    int getLevel();

}
