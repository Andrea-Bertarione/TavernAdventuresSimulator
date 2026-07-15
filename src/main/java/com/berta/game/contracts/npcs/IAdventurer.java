package com.berta.game.contracts.npcs;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.npcs.powers.IClass;

public interface IAdventurer {
    AdventureRank getRank();
    IClass getAdventurerClass();
    int getLevel();
    int getGold();
    String getAdventurerName();
    boolean isAdventurerAlive();

    void gainLevel();
    void addGold(int sum);
    void die();
    void revive();
}