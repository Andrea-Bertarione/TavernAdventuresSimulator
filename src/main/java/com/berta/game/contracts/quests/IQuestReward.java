package com.berta.game.contracts.quests;

import com.berta.game.contracts.items.IItem;

import java.util.List;

public interface IQuestReward {
    int getGold();
    List<IItem> getLoot();
}
