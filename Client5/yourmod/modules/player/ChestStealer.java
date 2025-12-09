/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1735
 *  net.minecraft.class_437
 *  net.minecraft.class_476
 */
package yourmod.modules.player;

import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_437;
import net.minecraft.class_476;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class ChestStealer
extends Module {
    private int delay = 0;

    public ChestStealer() {
        super("ChestStealer", "Automatically takes items from chests", ModuleCategory.PLAYER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        class_437 class_4372 = this.mc.field_1755;
        if (!(class_4372 instanceof class_476)) {
            return;
        }
        class_476 container = (class_476)class_4372;
        if (this.delay > 0) {
            --this.delay;
            return;
        }
        for (class_1735 slot : ((class_1707)container.method_17577()).field_7761) {
            if (slot.field_7871 == this.mc.field_1724.method_31548() || !slot.method_7681()) continue;
            this.mc.field_1761.method_2906(((class_1707)container.method_17577()).field_7763, slot.field_7874, 0, class_1713.field_7794, (class_1657)this.mc.field_1724);
            this.delay = 2;
            return;
        }
    }
}
