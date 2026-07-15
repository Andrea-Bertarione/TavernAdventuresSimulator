package com.berta.game.core.character.generators;

import com.berta.game.contracts.npcs.powers.IClass;
import com.berta.game.contracts.npcs.powers.IStat;

import java.util.List;
import java.util.Map;
import java.util.Random;

public class ClassGenerator {
    private static final List<IClass> CLASS_LIST = List.of(
            new Warrior(),
            new Rogue(),
            new Mage(),
            new Cleric(),
            new Ranger(),
            new Paladin(),
            new Berserker(),
            new Monk()
    );

    public static IClass getRandomClass(Random random) {
        return CLASS_LIST.get(random.nextInt(CLASS_LIST.size()));
    }

    // Stats
    public static class StrengthStat implements IStat {
        @Override
        public String getName() {
            return "Strength";
        }
    }

    public static class DexterityStat implements IStat {
        @Override
        public String getName() {
            return "Dexterity";
        }
    }

    public static class IntelligenceStat implements IStat {
        @Override
        public String getName() {
            return "Intelligence";
        }
    }

    public static class WisdomStat implements IStat {
        @Override
        public String getName() {
            return "Wisdom";
        }
    }

    public static class ConstitutionStat implements IStat {
        @Override
        public String getName() {
            return "Constitution";
        }
    }

    public static class CharismaStat implements IStat {
        @Override
        public String getName() {
            return "Charisma";
        }
    }

    // Classes
    private static class Warrior implements IClass {
        @Override
        public String getName() {
            return "Warrior";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    StrengthStat.class, 1.5,
                    ConstitutionStat.class, 1.3,
                    DexterityStat.class, 1.0,
                    IntelligenceStat.class, 0.7,
                    WisdomStat.class, 0.8,
                    CharismaStat.class, 0.9
            );
        }
    }

    private static class Rogue implements IClass {
        @Override
        public String getName() {
            return "Rogue";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    DexterityStat.class, 1.6,
                    IntelligenceStat.class, 1.1,
                    CharismaStat.class, 1.0,
                    StrengthStat.class, 0.9,
                    ConstitutionStat.class, 0.9,
                    WisdomStat.class, 0.8
            );
        }
    }

    private static class Mage implements IClass {
        @Override
        public String getName() {
            return "Mage";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    IntelligenceStat.class, 1.8,
                    WisdomStat.class, 1.3,
                    DexterityStat.class, 0.9,
                    ConstitutionStat.class, 0.7,
                    StrengthStat.class, 0.5,
                    CharismaStat.class, 1.0
            );
        }
    }

    private static class Cleric implements IClass {
        @Override
        public String getName() {
            return "Cleric";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    WisdomStat.class, 1.7,
                    ConstitutionStat.class, 1.2,
                    CharismaStat.class, 1.1,
                    StrengthStat.class, 1.0,
                    DexterityStat.class, 0.8,
                    IntelligenceStat.class, 1.0
            );
        }
    }

    private static class Ranger implements IClass {
        @Override
        public String getName() {
            return "Ranger";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    DexterityStat.class, 1.4,
                    WisdomStat.class, 1.2,
                    StrengthStat.class, 1.1,
                    ConstitutionStat.class, 1.0,
                    IntelligenceStat.class, 0.9,
                    CharismaStat.class, 0.8
            );
        }
    }

    private static class Paladin implements IClass {
        @Override
        public String getName() {
            return "Paladin";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    StrengthStat.class, 1.4,
                    CharismaStat.class, 1.3,
                    ConstitutionStat.class, 1.2,
                    WisdomStat.class, 1.0,
                    DexterityStat.class, 0.8,
                    IntelligenceStat.class, 0.8
            );
        }
    }

    private static class Berserker implements IClass {
        @Override
        public String getName() {
            return "Berserker";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    StrengthStat.class, 1.7,
                    ConstitutionStat.class, 1.2,
                    DexterityStat.class, 1.0,
                    WisdomStat.class, 0.6,
                    IntelligenceStat.class, 0.5,
                    CharismaStat.class, 0.7
            );
        }
    }

    private static class Monk implements IClass {
        @Override
        public String getName() {
            return "Monk";
        }

        @Override
        public Map<Class<? extends IStat>, Double> getStatMulti() {
            return Map.of(
                    DexterityStat.class, 1.3,
                    WisdomStat.class, 1.4,
                    ConstitutionStat.class, 1.1,
                    StrengthStat.class, 1.0,
                    IntelligenceStat.class, 0.9,
                    CharismaStat.class, 0.8
            );
        }
    }
}