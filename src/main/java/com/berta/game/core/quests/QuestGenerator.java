package com.berta.game.core.quests;

import com.berta.game.contracts.quests.IQuest;
import com.berta.game.core.quests.types.DungeonQuest;
import org.reflections.Reflections;

import java.util.*;

public class QuestGenerator {
    private static final Reflections reflections = new Reflections("com.berta.game.core.quests.types");

    public static IQuest generateQuest(long seed) {
        Set<Class<? extends IQuest>> allClasses =
                reflections.getSubTypesOf(IQuest.class);

        List<Class<? extends  IQuest>> questList = new ArrayList<>(allClasses.stream().toList());
        Collections.shuffle(questList, new Random(seed));

        try {
            return questList.getFirst().getDeclaredConstructor().newInstance();
        }
        catch (Exception e) {
            System.out.println("Error while generating quest: " + e.getMessage() + " - defaulting to DungeonQuest");
            return new DungeonQuest();
        }
    }
}
