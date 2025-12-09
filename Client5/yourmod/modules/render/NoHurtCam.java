/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class NoHurtCam
extends Module {
    public static boolean isEnabled = false;

    public NoHurtCam() {
        super("NoHurtCam", "Disables screen shake when hurt", ModuleCategory.RENDER);
    }

    @Override
    public void onEnable() {
        isEnabled = true;
    }

    @Override
    public void onDisable() {
        isEnabled = false;
    }

    @Override
    public void onTick() {
    }
}
