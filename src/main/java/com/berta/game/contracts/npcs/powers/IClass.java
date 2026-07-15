package com.berta.game.contracts.npcs.powers;

import java.util.Map;

public interface IClass {
    String getName();
    Map<Class<? extends IStat>, Double> getStatMulti();
}
