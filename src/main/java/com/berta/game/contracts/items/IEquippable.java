package com.berta.game.contracts.items;

import com.berta.game.contracts.enums.EquipmentSlot;

public interface IEquippable extends IItem {
    EquipmentSlot getSlot();
}
