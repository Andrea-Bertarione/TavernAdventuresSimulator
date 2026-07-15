package com.berta.game.core.character;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.npcs.IAdventurer;
import com.berta.game.contracts.npcs.IParty;
import com.berta.game.contracts.quests.IQuest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Party implements IParty {
    private final List<IAdventurer> adventurerList;

    private int leaderIndex;
    private IQuest currentQuest;
    private boolean questRunning;
    private boolean disbanded;

    public Party(List<IAdventurer> adventurers) {
        this.adventurerList = new ArrayList<>(adventurers);
        this.leaderIndex = 0;
        this.currentQuest = null;
        this.questRunning = false;
        this.disbanded = false;
    }

    public Party() {
        this.adventurerList = new ArrayList<>();
        this.leaderIndex = 0;
        this.currentQuest = null;
        this.questRunning = false;
        this.disbanded = false;
    }

    public static Party of(List<IAdventurer> adventurers) {
        return new Party(adventurers);
    }

    @Override
    public synchronized void addMember(IAdventurer adventurer) {
        if (disbanded) {
            throw new IllegalStateException("Cannot add members to a disbanded party");
        }
        adventurerList.add(adventurer);
    }

    @Override
    public synchronized List<IAdventurer> getMembers() {
        return List.copyOf(adventurerList);
    }

    @Override
    public synchronized int getAverageLevel() {
        if (adventurerList.isEmpty()) {
            return 0;
        }
        return adventurerList.stream()
                .mapToInt(IAdventurer::getLevel)
                .sum() / adventurerList.size();
    }

    @Override
    public synchronized AdventureRank getPartyRank() {
        if (adventurerList.isEmpty()) {
            return AdventureRank.NOVICE;
        }

        int avgOrdinal = adventurerList.stream()
                .mapToInt(adventurer -> adventurer.getRank().ordinal())
                .sum() / adventurerList.size();

        return AdventureRank.fromInt(avgOrdinal);
    }

    public synchronized IAdventurer getLeader() {
        if (adventurerList.isEmpty()) {
            return null;
        }
        return adventurerList.get(leaderIndex);
    }

    public synchronized boolean isLeader(IAdventurer adventurer) {
        return !adventurerList.isEmpty() && adventurerList.get(leaderIndex).equals(adventurer);
    }

    public synchronized Optional<IQuest> getCurrentQuest() {
        return Optional.ofNullable(currentQuest);
    }

    public synchronized boolean isQuestRunning() {
        return questRunning;
    }

    public synchronized boolean isDisbanded() {
        return disbanded;
    }

    public synchronized void startQuest(IQuest quest) {
        if (disbanded) {
            throw new IllegalStateException("Party is disbanded");
        }
        currentQuest = quest;
        questRunning = true;

        notifyAll();
    }

    public synchronized void completeQuest(Random random) {
        currentQuest = null;
        questRunning = false;

        int roll = random.nextInt(5) + 1;
        if (roll == 5) {
            disbanded = true;
        } else {
            leaderIndex = roll - 1;
            if (leaderIndex >= adventurerList.size()) {
                leaderIndex = 0;
            }
        }

        notifyAll();
    }
}