/*
 * Decompiled with CFR 0.152.
 */
package yourmod.utils;

public class RotationManager {
    private static float serverYaw = 0.0f;
    private static float serverPitch = 0.0f;
    private static float headYaw = 0.0f;
    private static float headPitch = 0.0f;
    private static boolean rotating = false;

    public static void setRotation(float yaw, float pitch) {
        serverYaw = yaw;
        serverPitch = pitch;
        headYaw = yaw;
        headPitch = pitch;
        rotating = true;
    }

    public static void resetRotation() {
        rotating = false;
    }

    public static float getServerYaw() {
        return serverYaw;
    }

    public static float getServerPitch() {
        return serverPitch;
    }

    public static float getHeadYaw() {
        return headYaw;
    }

    public static float getHeadPitch() {
        return headPitch;
    }

    public static boolean isRotating() {
        return rotating;
    }
}
