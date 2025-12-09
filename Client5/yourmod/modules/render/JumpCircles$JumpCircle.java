/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules.render;

public static class JumpCircles.JumpCircle {
    public final double x;
    public final double y;
    public final double z;
    public final long createdAt;

    public JumpCircles.JumpCircle(double x, double y, double z, long createdAt) {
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
