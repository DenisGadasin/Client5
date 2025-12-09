/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 */
package yourmod.modules.movement;

import net.minecraft.class_243;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Speed
extends Module {
    private static float speed = 1.5f;

    public Speed() {
        super("Speed", "Increases movement speed", ModuleCategory.MOVEMENT);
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
        if (this.mc.field_1724.method_24828() && (this.mc.field_1724.field_3913.field_3905 != 0.0f || this.mc.field_1724.field_3913.field_3907 != 0.0f)) {
            class_243 velocity = this.mc.field_1724.method_18798();
            this.mc.field_1724.method_18800(velocity.field_1352 * (double)speed, velocity.field_1351, velocity.field_1350 * (double)speed);
        }
    }

    public static float getSpeed() {
        return speed;
    }

    public static void setSpeed(float newSpeed) {
        speed = newSpeed;
    }
}
