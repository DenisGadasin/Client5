/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.movement;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Sprint
extends Module {
    public Sprint() {
        super("Sprint", "Always sprint", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_5728(false);
        }
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        if (this.mc.field_1724.field_3913.field_3905 > 0.0f && !this.mc.field_1724.method_5715()) {
            this.mc.field_1724.method_5728(true);
        }
    }
}
