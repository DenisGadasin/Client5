/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.movement;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class Step
extends Module {
    private float originalStepHeight = 0.6f;

    public Step() {
        super("Step", "Step up full blocks", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onEnable() {
        if (this.mc.field_1724 != null) {
            this.originalStepHeight = this.mc.field_1724.method_49476();
        }
    }

    @Override
    public void onDisable() {
        if (this.mc.field_1724 != null) {
            this.mc.field_1724.method_49477(this.originalStepHeight);
        }
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        this.mc.field_1724.method_49477(1.0f);
    }
}
