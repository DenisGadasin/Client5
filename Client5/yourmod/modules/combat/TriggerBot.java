/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1569
 *  net.minecraft.class_1657
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_3966
 */
package yourmod.modules.combat;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;
import yourmod.utils.FriendManager;

public class TriggerBot
extends Module {
    public TriggerBot() {
        super("TriggerBot", "Automatically attacks entity you're looking at", ModuleCategory.COMBAT);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
        class_1657 player;
        if (this.mc.field_1724 == null || this.mc.field_1687 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.mc.field_1724.method_7261(0.5f) < 1.0f) {
            return;
        }
        if (this.mc.field_1765 == null || this.mc.field_1765.method_17783() != class_239.class_240.field_1331) {
            return;
        }
        class_1297 target = ((class_3966)this.mc.field_1765).method_17782();
        if (!(target instanceof class_1309)) {
            return;
        }
        class_1309 living = (class_1309)target;
        if (!living.method_5805()) {
            return;
        }
        if (living instanceof class_1657 ? FriendManager.isFriend((player = (class_1657)living).method_5477().getString()) : !(living instanceof class_1569)) {
            return;
        }
        this.mc.field_1761.method_2918((class_1657)this.mc.field_1724, (class_1297)living);
        this.mc.field_1724.method_6104(class_1268.field_5808);
    }
}
