package com.berta.game.contracts.quests;

import com.berta.game.contracts.enums.QuestResult;

public interface IQuestResult {
    IQuest getSourceQuest();
    QuestResult getQuestResultState();

}
