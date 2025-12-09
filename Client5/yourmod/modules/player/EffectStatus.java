/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.player;

import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class EffectStatus
extends Module {
    private static boolean moduleEnabled = false;
    public static int windowX = 10;
    public static int windowY = 100;

    public EffectStatus() {
        super("EffectStatus", "Shows active effects in a draggable window", ModuleCategory.PLAYER);
    }

    @Override
    public void onEnable() {
        moduleEnabled = true;
    }

    @Override
    public void onDisable() {
        moduleEnabled = false;
    }

    @Override
    public void onTick() {
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static void setWindowPosition(int x, int y) {
        windowX = x;
        windowY = y;
    }

    public static int getWindowX() {
        return windowX;
    }

    public static int getWindowY() {
        return windowY;
    }
}
