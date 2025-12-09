/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 */
package yourmod.modules.misc;

import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoFish
extends Module {
    private boolean fishingStarted = false;
    private int waitTimer = 0;

    public AutoFish() {
        super("AutoFish", "Automatically fishes", ModuleCategory.MISC);
    }

    @Override
    public void onEnable() {
        this.fishingStarted = false;
        this.waitTimer = 0;
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.mc.field_1724.method_6047().method_7909() != class_1802.field_8378) {
            return;
        }
        if (this.mc.field_1724.field_7513 != null) {
            if (this.mc.field_1724.field_7513.method_26088() && this.mc.field_1724.field_7513.method_18798().field_1351 < -0.05) {
                this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                this.waitTimer = 20;
                this.fishingStarted = false;
            }
        } else if (!this.fishingStarted && this.waitTimer <= 0) {
            this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
            this.fishingStarted = true;
        }
        if (this.waitTimer > 0) {
            --this.waitTimer;
        }
    }
}
