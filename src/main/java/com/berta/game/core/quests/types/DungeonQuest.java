package com.berta.game.core.quests.types;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.enums.QuestDifficulty;
import com.berta.game.contracts.npcs.IAdventurer;
import com.berta.game.contracts.npcs.IParty;
import com.berta.game.contracts.quests.IQuest;
import com.berta.game.contracts.quests.IQuestReward;
import com.berta.game.core.loot.LootGenerator;

import java.util.Random;
import java.util.UUID;

public class DungeonQuest implements IQuest {
    private final Random random;
    private final UUID id;
    private final QuestDifficulty questDifficulty;
    private final AdventureRank questRank;
    private final IQuestReward reward;

    public DungeonQuest() {
        this(System.currentTimeMillis());
    }

    public DungeonQuest(long seed) {
        random = new Random(seed);

        id = new UUID(random.nextLong(), random.nextLong());
        questDifficulty = QuestDifficulty.values()[random.nextInt(QuestDifficulty.values().length)];
        questRank = AdventureRank.values()[random.nextInt(AdventureRank.values().length)];
        reward = LootGenerator.generateReward(random.nextLong(), this);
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

    @Override
    public void depart(IParty party) {
        try {
            Thread.sleep(250L + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        double partyPower = computePartyPower(party);
        double questPower = computeQuestPower();

        double successChance = clamp(0.10, 0.95, partyPower / (partyPower + questPower));
        boolean success = random.nextDouble() < successChance;

        if (success) {
            for (IAdventurer adventurer : party.getMembers()) {
                if (adventurer.isAdventurerAlive()) {
                    adventurer.gainLevel();
                }

                IQuestReward reward = getReward();
                adventurer.addGold(reward.getGold()/party.getMembers().size());
            }
        } else {
            for (IAdventurer adventurer : party.getMembers()) {
                if (adventurer.isAdventurerAlive() && random.nextDouble() < 0.25) {
                    adventurer.die();
                }
            }
        }
    }

    @Override
    public void depart(IAdventurer adventurer) {
        try {
            Thread.sleep(250L + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        double adventurerPower = computeAdventurerPower(adventurer);
        double questPower = computeQuestPower() * 0.75;

        double successChance = clamp(0.05, 0.90, adventurerPower / (adventurerPower + questPower));
        boolean success = random.nextDouble() < successChance;

        if (success) {
            if (adventurer.isAdventurerAlive()) {
                adventurer.gainLevel();
            }

            IQuestReward reward = getReward();
            adventurer.addGold(reward.getGold());
        } else {
            if (adventurer.isAdventurerAlive() && random.nextDouble() < 0.50) {
                adventurer.die();
            }
        }
    }

    private double computePartyPower(IParty party) {
        double avgLevel = party.getAverageLevel();
        double rankScore = rankScore(party.getPartyRank());
        double sizeBonus = Math.max(1, party.getMembers().size()) * 2.5;
        return avgLevel * 1.5 + rankScore * 8 + sizeBonus;
    }

    private double computeAdventurerPower(IAdventurer adventurer) {
        double levelScore = adventurer.getLevel() * 1.5;
        double rankScore = rankScore(adventurer.getRank()) * 8;
        return levelScore + rankScore;
    }

    private double computeQuestPower() {
        double difficultyScore = difficultyScore(questDifficulty);
        double rankScore = rankScore(questRank);
        return difficultyScore * 10 + rankScore * 8;
    }

    private double difficultyScore(QuestDifficulty difficulty) {
        return switch (difficulty) {
            case EASY -> 1.0;
            case MEDIUM -> 2.5;
            case HARD -> 5;
        };
    }

    private double rankScore(AdventureRank rank) {
        return switch (rank) {
            case NOVICE -> 1.0;
            case INTERMEDIATE -> 2.0;
            case EXPERT -> 3.0;
            case ELITE -> 4.0;
            case IMPERIAL -> 5.0;
            case GOD -> 6.0;
        };
    }

    private double clamp(double min, double max, double value) {
        return Math.clamp(value, min, max);
    }
}