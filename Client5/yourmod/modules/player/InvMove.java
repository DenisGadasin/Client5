/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_476
 *  net.minecraft.class_490
 */
package yourmod.modules.player;

import net.minecraft.class_476;
import net.minecraft.class_490;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class InvMove
extends Module {
    public InvMove() {
        super("InvMove", "Move while in inventory", ModuleCategory.PLAYER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        if (this.mc.field_1755 instanceof class_490 || this.mc.field_1755 instanceof class_476) {
            this.mc.field_1724.field_3913.field_3905 = 0.0f;
            this.mc.field_1724.field_3913.field_3907 = 0.0f;
            if (this.mc.field_1690.field_1894.method_1434()) {
                this.mc.field_1724.field_3913.field_3905 += 1.0f;
            }
            if (this.mc.field_1690.field_1881.method_1434()) {
                this.mc.field_1724.field_3913.field_3905 -= 1.0f;
            }
            if (this.mc.field_1690.field_1913.method_1434()) {
                this.mc.field_1724.field_3913.field_3907 += 1.0f;
            }
            if (this.mc.field_1690.field_1849.method_1434()) {
                this.mc.field_1724.field_3913.field_3907 -= 1.0f;
            }
            if (this.mc.field_1690.field_1903.method_1434()) {
                this.mc.field_1724.method_6043();
            }
        }
    }
}
