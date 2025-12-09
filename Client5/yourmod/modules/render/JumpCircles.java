/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class JumpCircles
extends Module {
    private static boolean moduleEnabled = false;
    private static final List<JumpCircle> circles = new ArrayList<JumpCircle>();
    private boolean wasOnGround = true;

    public JumpCircles() {
        super("JumpCircles", "Shows white circles when jumping", ModuleCategory.RENDER);
    }

    @Override
    public void onEnable() {
        moduleEnabled = true;
        circles.clear();
    }

    @Override
    public void onDisable() {
        moduleEnabled = false;
        circles.clear();
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null) {
            return;
        }
        boolean onGround = this.mc.field_1724.method_24828();
        if (this.wasOnGround && !onGround && this.mc.field_1724.method_18798().field_1351 > 0.0) {
            circles.add(new JumpCircle(this.mc.field_1724.method_23317(), this.mc.field_1724.method_23318(), this.mc.field_1724.method_23321(), System.currentTimeMillis()));
        }
        this.wasOnGround = onGround;
        long now = System.currentTimeMillis();
        Iterator<JumpCircle> it = circles.iterator();
        while (it.hasNext()) {
            if (now - it.next().createdAt <= 1000L) continue;
            it.remove();
        }
    }

    public static List<JumpCircle> getCircles() {
        return circles;
    }

    public static boolean isModuleEnabled() {
        return moduleEnabled;
    }

    public static class JumpCircle {
        public final double x;
        public final double y;
        public final double z;
        public final long createdAt;

        public JumpCircle(double x, double y, double z, long createdAt) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.createdAt = createdAt;
        }

        public float getAlpha() {
            long age = System.currentTimeMillis() - this.createdAt;
            return Math.max(0.0f, 1.0f - (float)age / 1000.0f);
        }

        public float getRadius() {
            long age = System.currentTimeMillis() - this.createdAt;
            return 0.5f + (float)age / 1000.0f * 1.5f;
        }
    }
}
