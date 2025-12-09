/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class ESP
extends Module {
    public static boolean showPlayers = true;
    public static boolean showMobs = true;

    public ESP() {
        super("ESP", "See entities through walls", ModuleCategory.RENDER);
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public void onTick() {
    }

    public static boolean isShowPlayers() {
        return showPlayers;
    }

    public static boolean isShowMobs() {
        return showMobs;
    }
}
