package com.berta.game.contracts.enums;

public enum AdventureRank {
    NOVICE,
    INTERMEDIATE,
    EXPERT,
    ELITE,
    IMPERIAL,
    GOD;

    public static AdventureRank fromInt(int value) {
        return switch (value) {
            case 0 -> NOVICE;
            case 1 -> INTERMEDIATE;
            case 2 -> EXPERT;
            case 3 -> ELITE;
            case 4 -> IMPERIAL;
            case 5 -> GOD;
            default -> throw new IllegalArgumentException("Invalid AdventureRank value: " + value);
        };
    }
}