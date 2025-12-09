/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 */
package yourmod.modules.combat;

import net.minecraft.class_243;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Velocity
extends Module {
    public Velocity() {
        super("Velocity", "Reduces knockback from attacks", ModuleCategory.COMBAT);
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
        if (this.mc.field_1724.field_6235 > 0) {
            class_243 velocity = this.mc.field_1724.method_18798();
            this.mc.field_1724.method_18800(velocity.field_1352 * 0.0, velocity.field_1351, velocity.field_1350 * 0.0);
        }
    }
}
