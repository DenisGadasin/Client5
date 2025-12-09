/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.ClientModInitializer
 *  net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  org.lwjgl.glfw.GLFW
 */
package yourmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.lwjgl.glfw.GLFW;
import yourmod.modules.ModuleManager;
import yourmod.render.EntityRenderer;
import yourmod.render.HudRenderer;
import yourmod.ui.ClickGuiScreen;

public class FaeroClient
implements ClientModInitializer {
    public static final String MODID = "faeroclient";
    public static final String NAME = "FaeroClient";
    public static final String VERSION = "4.0";
    private static FaeroClient INSTANCE;
    private ModuleManager moduleManager;
    private boolean guiKeyPressed = false;

    public void onInitializeClient() {
        INSTANCE = this;
        this.moduleManager = new ModuleManager();
        new HudRenderer().register();
        new EntityRenderer().register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.field_1724 != null) {
                boolean currentlyPressed;
                boolean bl = currentlyPressed = GLFW.glfwGetKey((long)class_310.method_1551().method_22683().method_4490(), (int)344) == 1;
                if (currentlyPressed && !this.guiKeyPressed) {
                    if (client.field_1755 instanceof ClickGuiScreen) {
                        client.method_1507(null);
                    } else {
                        client.method_1507((class_437)new ClickGuiScreen());
                    }
                }
                this.guiKeyPressed = currentlyPressed;
                this.moduleManager.onTick();
            }
        });
        System.out.println("[FaeroClient] v4.0 loaded!");
    }

    public static FaeroClient getInstance() {
        return INSTANCE;
    }

    public ModuleManager getModuleManager() {
        return this.moduleManager;
    }
}
