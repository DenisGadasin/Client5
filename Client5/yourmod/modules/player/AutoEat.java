/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 */
package yourmod.modules.player;

import net.minecraft.class_1799;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoEat
extends Module {
    private boolean wasEating = false;

    public AutoEat() {
        super("AutoEat", "Automatically eat when hungry", ModuleCategory.PLAYER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
        if (this.wasEating && this.mc.field_1690.field_1904.method_1434()) {
            this.mc.field_1690.field_1904.method_23481(false);
        }
    }

    @Override
    public void onTick() {
        int foodSlot;
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.mc.field_1724.method_7344().method_7586() <= 14 && (foodSlot = this.findFoodSlot()) != -1) {
            this.mc.field_1724.method_31548().field_7545 = foodSlot;
            this.mc.field_1690.field_1904.method_23481(true);
            this.wasEating = true;
            return;
        }
        if (this.wasEating) {
            this.mc.field_1690.field_1904.method_23481(false);
            this.wasEating = false;
        }
    }

    private int findFoodSlot() {
        for (int i = 0; i < 9; ++i) {
            class_1799 stack = this.mc.field_1724.method_31548().method_5438(i);
            if (!stack.method_7909().method_19263()) continue;
            return i;
        }
        return -1;
    }
}
