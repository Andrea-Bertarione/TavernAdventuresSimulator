package com.berta.game.core.character;

import com.berta.game.contracts.enums.AdventureRank;
import com.berta.game.contracts.npcs.IAdventurer;
import com.berta.game.contracts.npcs.IParty;
import com.berta.game.contracts.npcs.powers.IClass;
import com.berta.game.contracts.quests.IQuest;
import com.berta.game.core.Tavern;
import com.berta.game.core.character.generators.ClassGenerator;
import com.berta.game.core.character.generators.NameGenerator;
import com.berta.game.core.tavern.QuestBoard;
import com.berta.game.core.tavern.TavernTable;

import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public class Adventurer implements IAdventurer, Runnable {
    private final Random random;
    private final Tavern tavern;

    private final String name;
    private final UUID id;
    private final IClass adventurerClass;

    private AdventureRank rank;
    private int level;
    private int gold;
    private boolean alive;

    public Adventurer(Tavern tavern, long seed) {
        this.tavern = tavern;
        random = new Random(seed);

        id = new UUID(random.nextLong(), random.nextLong());
        name = NameGenerator.getRandomName(random);
        adventurerClass = ClassGenerator.getRandomClass(random);
        level = random.nextInt(50);
        gold = random.nextInt(500);
        alive = true;

        updateRank();

        System.out.printf(
                "[SPAWN] %s (%s) class=%s rank=%s level=%d gold=%d thread=%s%n",
                name,
                id,
                adventurerClass.getName(),
                rank,
                level,
                gold,
                Thread.currentThread().getName()
        );
    }

    @Override
    public AdventureRank getRank() {
        return rank;
    }

    @Override
    public IClass getAdventurerClass() {
        return adventurerClass;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public int getGold() {
        return gold;
    }

    @Override
    public String getAdventurerName() {
        return name;
    }

    @Override
    public boolean isAdventurerAlive() {
        return alive;
    }

    @Override
    public void gainLevel() {
        if (!alive) {
            return;
        }

        int oldLevel = level;
        AdventureRank oldRank = rank;

        if (level < 100) {
            level++;
        }

        updateRank();

        System.out.printf(
                "[LEVEL UP] %s level %d -> %d, rank %s -> %s%n",
                name,
                oldLevel,
                level,
                oldRank,
                rank
        );
    }

    @Override
    public void addGold(int sum) {
        int oldGold = gold;
        gold += sum;

        System.out.printf(
                "[GOLD] %s gold %d -> %d (+%d)%n",
                name,
                oldGold,
                gold,
                sum
        );
    }

    @Override
    public void die() {
        alive = false;
        System.out.printf("[DEAD] %s has died.%n", name);
    }

    @Override
    public void revive() {
        alive = true;
        System.out.printf("[REVIVE] %s is alive again.%n", name);
    }

    public UUID getAdventurerId() {
        return id;
    }

    private void updateRank() {
        if (level >= 90) {
            rank = AdventureRank.GOD;
        } else if (level >= 75) {
            rank = AdventureRank.IMPERIAL;
        } else if (level >= 60) {
            rank = AdventureRank.ELITE;
        } else if (level >= 40) {
            rank = AdventureRank.EXPERT;
        } else if (level >= 20) {
            rank = AdventureRank.INTERMEDIATE;
        } else {
            rank = AdventureRank.NOVICE;
        }
    }

    @Override
    public void run() {
        System.out.printf(
                "[RUN] %s started on thread=%s%n",
                name,
                Thread.currentThread().getName()
        );

        while (isAdventurerAlive()) {
            int choice = random.nextInt(2);

            System.out.printf(
                    "[CHOICE] %s decided to %s%n",
                    name,
                    choice == 0 ? "go solo" : "look for a party"
            );

            if (choice == 0) {
                QuestBoard chosenQuestBoard = tavern.getRandomQuestBoard();

                System.out.printf(
                        "[SOLO] %s is checking a quest board%n",
                        name
                );

                try {
                    IQuest quest = chosenQuestBoard.acceptQuest();

                    System.out.printf(
                            "[SOLO] %s accepted quest id=%s diff=%s rank=%s%n",
                            name,
                            quest.getID(),
                            quest.getDifficulty(),
                            quest.getQuestRank()
                    );

                    quest.depart(this);

                    System.out.printf(
                            "[SOLO] %s finished quest id=%s%n",
                            name,
                            quest.getID()
                    );
                } catch (InterruptedException e) {
                    System.out.printf("[INTERRUPTED] %s interrupted during solo flow%n", name);
                    Thread.currentThread().interrupt();
                    return;
                }

            } else {
                TavernTable tavernTable = tavern.getRandomTable();

                System.out.printf(
                        "[PARTY] %s is trying to sit at a table%n",
                        name
                );

                try {
                    Optional<IParty> result = tavernTable.sit(this);

                    if (result.isPresent()) {
                        IParty party = result.get();

                        System.out.printf(
                                "[PARTY] %s joined a party with %d members%n",
                                name,
                                party.getMembers().size()
                        );

                        while (isAdventurerAlive() && !party.isDisbanded()) {
                            IQuest questToRun = null;
                            boolean iAmLeader;

                            synchronized (party) {
                                while (!party.isDisbanded()
                                        && (party.isQuestRunning() || !party.isLeader(this))) {
                                    System.out.printf(
                                            "[WAIT] %s waiting. leader=%s questRunning=%s disbanded=%s%n",
                                            name,
                                            party.getLeader() != null ? party.getLeader().getAdventurerName() : "none",
                                            party.isQuestRunning(),
                                            party.isDisbanded()
                                    );
                                    party.wait();
                                }

                                if (party.isDisbanded()) {
                                    System.out.printf(
                                            "[DISBANDED] %s noticed the party was disbanded%n",
                                            name
                                    );
                                    break;
                                }

                                iAmLeader = party.isLeader(this);

                                if (iAmLeader) {
                                    System.out.printf(
                                            "[LEADER] %s is the leader and will pick a quest%n",
                                            name
                                    );

                                    QuestBoard chosenQuestBoard = tavern.getRandomQuestBoard();
                                    questToRun = chosenQuestBoard.acceptQuest();

                                    System.out.printf(
                                            "[LEADER] %s accepted party quest id=%s diff=%s rank=%s%n",
                                            name,
                                            questToRun.getID(),
                                            questToRun.getDifficulty(),
                                            questToRun.getQuestRank()
                                    );

                                    party.startQuest(questToRun);
                                }
                            }

                            if (iAmLeader) {
                                System.out.printf(
                                        "[QUEST START] Leader %s is running quest id=%s for party size=%d%n",
                                        name,
                                        questToRun.getID(),
                                        party.getMembers().size()
                                );

                                questToRun.depart(party);

                                System.out.printf(
                                        "[QUEST END] Leader %s completed quest id=%s%n",
                                        name,
                                        questToRun.getID()
                                );

                                synchronized (party) {
                                    party.completeQuest(random);

                                    System.out.printf(
                                            "[PARTY UPDATE] After quest, disbanded=%s newLeader=%s%n",
                                            party.isDisbanded(),
                                            party.isDisbanded() || party.getLeader() == null
                                                    ? "none"
                                                    : party.getLeader().getAdventurerName()
                                    );
                                }
                            }
                        }
                    } else {
                        System.out.printf(
                                "[TABLE] %s sat down but no full party was formed yet%n",
                                name
                        );
                    }
                } catch (InterruptedException e) {
                    System.out.printf("[INTERRUPTED] %s interrupted during party flow%n", name);
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            try {
                Thread.sleep(random.nextInt(5000));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.printf("[EXIT] %s thread is terminating%n", name);
    }
}