/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback
 *  net.minecraft.class_1292
 *  net.minecraft.class_1293
 *  net.minecraft.class_243
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_287$class_7433
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_757
 *  org.joml.Matrix4f
 */
package yourmod.render;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_757;
import org.joml.Matrix4f;
import yourmod.modules.Module;
import yourmod.modules.ModuleManager;
import yourmod.modules.player.EffectStatus;
import yourmod.modules.render.CustomCrosshair;

public class HudRenderer
implements HudRenderCallback {
    private final class_310 mc = class_310.method_1551();
    private float gradientOffset = 0.0f;

    public void register() {
        HudRenderCallback.EVENT.register((Object)this);
    }

    public void onHudRender(class_332 ctx, float tickDelta) {
        if (this.mc.field_1724 == null || this.mc.field_1690.field_1842) {
            return;
        }
        this.gradientOffset += 0.02f;
        if ((double)this.gradientOffset > Math.PI * 2) {
            this.gradientOffset = 0.0f;
        }
        this.renderLeftHud(ctx);
        this.renderRightHud(ctx);
        if (CustomCrosshair.isModuleEnabled()) {
            this.renderCustomCrosshair(ctx);
        }
        if (EffectStatus.isModuleEnabled()) {
            this.renderEffectStatusWindow(ctx);
        }
    }

    private void renderLeftHud(class_332 ctx) {
        int y = 4;
        int x = 4;
        String clientName = "FaeroClient 4.0";
        this.renderGradientText(ctx, clientName, x, y);
        int fps = this.mc.method_47599();
        String fpsText = "FPS: " + fps;
        int fpsColor = fps >= 60 ? -11141291 : (fps >= 30 ? -171 : -43691);
        ctx.method_51433(this.mc.field_1772, fpsText, x, y + 14, fpsColor, false);
        y += 24;
        if (this.mc.field_1724 != null) {
            class_243 pos = this.mc.field_1724.method_19538();
            String posText = String.format("XYZ: %.1f, %.1f, %.1f", pos.field_1352, pos.field_1351, pos.field_1350);
            ctx.method_51433(this.mc.field_1772, posText, x, y, -5592406, false);
        }
    }

    private void renderGradientText(class_332 ctx, String text, int x, int y) {
        ctx.method_51433(this.mc.field_1772, text, x + 1, y + 1, 0x55000000, false);
        int charX = x;
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            float phase = this.gradientOffset + (float)i * 0.3f;
            float t = (float)(Math.sin(phase) * 0.5 + 0.5);
            int r = (int)(139.0f + 116.0f * t);
            int g = (int)(69.0f + 71.0f * t);
            int b = (int)(19.0f + -19.0f * t);
            int color = 0xFF000000 | r << 16 | g << 8 | b;
            ctx.method_51433(this.mc.field_1772, String.valueOf(c), charX, y, color, false);
            charX += this.mc.field_1772.method_1727(String.valueOf(c));
        }
    }

    private void renderRightHud(class_332 ctx) {
        if (ModuleManager.getInstance() == null) {
            return;
        }
        List enabledModules = ModuleManager.getInstance().getModules().stream().filter(Module::isEnabled).sorted((a, b) -> this.mc.field_1772.method_1727(b.getName()) - this.mc.field_1772.method_1727(a.getName())).collect(Collectors.toList());
        if (enabledModules.isEmpty()) {
            return;
        }
        int screenWidth = this.mc.method_22683().method_4486();
        int y = 4;
        for (Module module : enabledModules) {
            String name = module.getName();
            int width = this.mc.field_1772.method_1727(name);
            int xPos = screenWidth - width - 4;
            ctx.method_25294(xPos - 2, y - 1, screenWidth - 2, y + 9, -1879048192);
            ctx.method_25294(screenWidth - 2, y - 1, screenWidth, y + 9, -29696);
            ctx.method_51433(this.mc.field_1772, name, xPos, y, -1, false);
            y += 11;
        }
    }

    private void renderCustomCrosshair(class_332 ctx) {
        if (this.mc.field_1724 == null) {
            return;
        }
        int centerX = this.mc.method_22683().method_4486() / 2;
        int centerY = this.mc.method_22683().method_4502() / 2;
        float cooldown = this.mc.field_1724.method_7261(0.0f);
        int radius = 8;
        int baseColor = cooldown >= 1.0f ? -1 : -7829368;
        int fillColor = -29696;
        this.drawCircleOutline(ctx, centerX, centerY, radius, baseColor, 32);
        if (cooldown < 1.0f) {
            this.drawCircleArc(ctx, centerX, centerY, radius, fillColor, cooldown, 32);
        }
        if (cooldown < 1.0f) {
            float angle = (float)(System.currentTimeMillis() % 1000L) / 1000.0f * 360.0f;
            this.drawRotatingDot(ctx, centerX, centerY, radius + 2, angle, -1);
        }
    }

    private void drawCircleOutline(class_332 ctx, int centerX, int centerY, int radius, int color, int segments) {
        float a = (float)(color >> 24 & 0xFF) / 255.0f;
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 buffer = class_289.method_1348().method_1349();
        buffer.method_1328(class_293.class_5596.field_29345, class_290.field_1576);
        Matrix4f matrix = ctx.method_51448().method_23760().method_23761();
        for (int i = 0; i <= segments; ++i) {
            float angle = (float)((double)(i * 2) * Math.PI / (double)segments) - 1.5707964f;
            float px = (float)centerX + (float)Math.cos(angle) * (float)radius;
            float py = (float)centerY + (float)Math.sin(angle) * (float)radius;
            buffer.method_22918(matrix, px, py, 0.0f).method_22915(r, g, b, a).method_1344();
        }
        class_286.method_43433((class_287.class_7433)buffer.method_1326());
        RenderSystem.disableBlend();
    }

    private void drawCircleArc(class_332 ctx, int centerX, int centerY, int radius, int color, float progress, int segments) {
        float a = (float)(color >> 24 & 0xFF) / 255.0f;
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        RenderSystem.enableBlend();
        RenderSystem.setShader(class_757::method_34540);
        class_287 buffer = class_289.method_1348().method_1349();
        buffer.method_1328(class_293.class_5596.field_29345, class_290.field_1576);
        Matrix4f matrix = ctx.method_51448().method_23760().method_23761();
        int arcSegments = (int)((float)segments * progress);
        if (arcSegments > 0) {
            for (int i = 0; i <= arcSegments; ++i) {
                float angle = (float)((double)(i * 2) * Math.PI * (double)progress / (double)arcSegments) - 1.5707964f;
                float px = (float)centerX + (float)Math.cos(angle) * (float)radius;
                float py = (float)centerY + (float)Math.sin(angle) * (float)radius;
                buffer.method_22918(matrix, px, py, 0.0f).method_22915(r, g, b, a).method_1344();
            }
        }
        class_286.method_43433((class_287.class_7433)buffer.method_1326());
        RenderSystem.disableBlend();
    }

    private void drawRotatingDot(class_332 ctx, int centerX, int centerY, int radius, float angleDegrees, int color) {
        float angle = (float)Math.toRadians(angleDegrees) - 1.5707964f;
        int x = centerX + (int)(Math.cos(angle) * (double)radius);
        int y = centerY + (int)(Math.sin(angle) * (double)radius);
        ctx.method_25294(x - 1, y - 1, x + 1, y + 1, color);
    }

    private void renderEffectStatusWindow(class_332 ctx) {
        if (this.mc.field_1724 == null) {
            return;
        }
        Collection effects = this.mc.field_1724.method_6026();
        int windowX = EffectStatus.getWindowX();
        int windowY = EffectStatus.getWindowY();
        int windowWidth = 160;
        int headerHeight = 22;
        int effectHeight = 22;
        int windowHeight = headerHeight + Math.max(effects.size(), 1) * effectHeight + 4;
        ctx.method_25294(windowX, windowY, windowX + windowWidth, windowY + windowHeight, -585491922);
        ctx.method_25296(windowX, windowY, windowX + windowWidth, windowY + headerHeight, -9741419, -11911047);
        ctx.method_51433(this.mc.field_1772, "Effects", windowX + 8, windowY + 7, -1, true);
        ctx.method_51433(this.mc.field_1772, "\u2697", windowX + windowWidth - 16, windowY + 7, -3355444, false);
        int y = windowY + headerHeight + 2;
        if (effects.isEmpty()) {
            ctx.method_51433(this.mc.field_1772, "No active effects", windowX + 8, y + 5, -7829368, false);
        } else {
            for (class_1293 effect : effects) {
                String effectName = effect.method_5579().method_5560().getString();
                int amplifier = effect.method_5578() + 1;
                String duration = class_1292.method_5577((class_1293)effect, (float)1.0f).getString();
                ctx.method_25294(windowX + 4, y, windowX + windowWidth - 4, y + effectHeight - 2, 0x40000000);
                String icon = this.getEffectIcon(effectName);
                ctx.method_51433(this.mc.field_1772, icon, windowX + 8, y + 5, -1, false);
                String displayName = effectName + " " + amplifier;
                if (displayName.length() > 14) {
                    displayName = displayName.substring(0, 12) + "..";
                }
                ctx.method_51433(this.mc.field_1772, displayName, windowX + 22, y + 5, -1, false);
                int timeWidth = this.mc.field_1772.method_1727(duration);
                ctx.method_25294(windowX + windowWidth - timeWidth - 12, y + 3, windowX + windowWidth - 8, y + effectHeight - 5, -15066578);
                ctx.method_51433(this.mc.field_1772, duration, windowX + windowWidth - timeWidth - 10, y + 5, -1, false);
                y += effectHeight;
            }
        }
    }

    private String getEffectIcon(String effectName) {
        String lowerName = effectName.toLowerCase();
        if (lowerName.contains("fire") || lowerName.contains("\u043e\u0433\u043d\u0435")) {
            return "\u2668";
        }
        if (lowerName.contains("night") || lowerName.contains("\u043d\u043e\u0447\u043d")) {
            return "\u263d";
        }
        if (lowerName.contains("strength") || lowerName.contains("\u0441\u0438\u043b")) {
            return "\u2694";
        }
        if (lowerName.contains("speed") || lowerName.contains("\u0441\u043a\u043e\u0440")) {
            return "\u2933";
        }
        if (lowerName.contains("regen") || lowerName.contains("\u0440\u0435\u0433\u0435\u043d")) {
            return "\u2764";
        }
        if (lowerName.contains("poison") || lowerName.contains("\u044f\u0434")) {
            return "\u2620";
        }
        if (lowerName.contains("resist") || lowerName.contains("\u0441\u043e\u043f\u0440")) {
            return "\u26e8";
        }
        if (lowerName.contains("jump") || lowerName.contains("\u043f\u0440\u044b\u0436")) {
            return "\u21e7";
        }
        if (lowerName.contains("slow") || lowerName.contains("\u043c\u0435\u0434\u043b")) {
            return "\u231b";
        }
        if (lowerName.contains("water") || lowerName.contains("\u0432\u043e\u0434")) {
            return "\u2248";
        }
        if (lowerName.contains("invis") || lowerName.contains("\u043d\u0435\u0432\u0438\u0434")) {
            return "\u2055";
        }
        if (lowerName.contains("absorb") || lowerName.contains("\u043f\u043e\u0433\u043b")) {
            return "\u2665";
        }
        return "\u2726";
    }
}
