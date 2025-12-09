/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_5819
 */
package yourmod.modules.misc;

import net.minecraft.class_5819;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AntiAFK
extends Module {
    private int timer = 0;
    private final class_5819 random = class_5819.method_43047();

    public AntiAFK() {
        super("AntiAFK", "Prevents AFK kick", ModuleCategory.MISC);
    }

    @Override
    public void onEnable() {
        this.timer = 0;
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        ++this.timer;
        if (this.timer >= 600) {
            this.timer = 0;
            float yaw = this.mc.field_1724.method_36454() + (this.random.method_43057() - 0.5f) * 10.0f;
            this.mc.field_1724.method_36456(yaw);
        }
    }
}
