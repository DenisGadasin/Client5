/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828$class_2831
 *  net.minecraft.class_3532
 */
package yourmod.modules.combat;

import java.util.Objects;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import yourmod.modules.Module;
import yourmod.modules.ModuleCategory;

public class AutoPearl
extends Module {
    private final float minDistance = 30.0f;
    private long lastPearlTime = 0L;
    private final long pearlCooldown = 3000L;
    private boolean isRotating = false;
    private float targetYaw = 0.0f;
    private float targetPitch = 0.0f;
    private float startYaw = 0.0f;
    private float startPitch = 0.0f;
    private long rotationStartTime = 0L;
    private final long rotationDuration = 200L;
    private class_1657 targetPlayer = null;

    public AutoPearl() {
        super("AutoPearl", "Auto throw pearl at distant players with smooth aim", ModuleCategory.COMBAT);
    }

    @Override
    public void onEnable() {
        this.lastPearlTime = 0L;
        this.isRotating = false;
        this.targetPlayer = null;
    }

    @Override
    public void onDisable() {
        this.isRotating = false;
        this.targetPlayer = null;
    }

    @Override
    public void onTick() {
        if (this.mc.field_1724 == null || this.mc.field_1687 == null || this.mc.field_1761 == null) {
            return;
        }
        if (this.isRotating && this.targetPlayer != null) {
            long elapsed = System.currentTimeMillis() - this.rotationStartTime;
            float f = elapsed;
            Objects.requireNonNull(this);
            float progress = Math.min(1.0f, f / 200.0f);
            float smoothProgress = 1.0f - (1.0f - progress) * (1.0f - progress);
            float[] newRotations = this.calculateHeadRotation((class_1297)this.targetPlayer);
            this.targetYaw = newRotations[0];
            this.targetPitch = newRotations[1];
            float currentYaw = this.lerpAngle(this.startYaw, this.targetYaw, smoothProgress);
            float currentPitch = class_3532.method_16439((float)smoothProgress, (float)this.startPitch, (float)this.targetPitch);
            this.mc.field_1724.method_36456(currentYaw);
            this.mc.field_1724.method_36457(currentPitch);
            if (progress >= 1.0f) {
                this.throwPearl();
                this.isRotating = false;
                this.targetPlayer = null;
                this.lastPearlTime = System.currentTimeMillis();
            }
            return;
        }
        long currentTime = System.currentTimeMillis();
        if (currentTime - this.lastPearlTime < this.pearlCooldown) {
            return;
        }
        class_1657 target = this.findDistantPlayer();
        if (target == null) {
            return;
        }
        int pearlSlot = this.findPearlSlot();
        if (pearlSlot == -1) {
            return;
        }
        this.targetPlayer = target;
        this.startYaw = this.mc.field_1724.method_36454();
        this.startPitch = this.mc.field_1724.method_36455();
        float[] rotations = this.calculateHeadRotation((class_1297)target);
        this.targetYaw = rotations[0];
        this.targetPitch = rotations[1];
        this.rotationStartTime = System.currentTimeMillis();
        this.isRotating = true;
        this.mc.field_1724.method_31548().field_7545 = pearlSlot;
    }

    private void throwPearl() {
        if (this.mc.field_1761 != null && this.mc.field_1724 != null) {
            this.mc.field_1724.field_3944.method_2883((class_2596)new class_2828.class_2831(this.mc.field_1724.method_36454(), this.mc.field_1724.method_36455(), this.mc.field_1724.method_24828()));
            this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
        }
    }

    private class_1657 findDistantPlayer() {
        class_1657 closest = null;
        double closestDist = Double.MAX_VALUE;
        for (class_1297 entity : this.mc.field_1687.method_18112()) {
            class_1657 player;
            if (!(entity instanceof class_1657) || (player = (class_1657)entity) == this.mc.field_1724 || !player.method_5805()) continue;
            double distance = this.mc.field_1724.method_5739((class_1297)player);
            Objects.requireNonNull(this);
            if (!(distance >= 30.0) || !(distance < closestDist)) continue;
            closest = player;
            closestDist = distance;
        }
        return closest;
    }

    private int findPearlSlot() {
        for (int i = 0; i < 9; ++i) {
            if (this.mc.field_1724.method_31548().method_5438(i).method_7909() != class_1802.field_8634) continue;
            return i;
        }
        return -1;
    }

    private float[] calculateHeadRotation(class_1297 target) {
        class_243 eyePos = this.mc.field_1724.method_33571();
        class_243 targetHeadPos = target.method_19538().method_1031(0.0, (double)target.method_17682(), 0.0);
        double diffX = targetHeadPos.field_1352 - eyePos.field_1352;
        double diffY = targetHeadPos.field_1351 - eyePos.field_1351;
        double diffZ = targetHeadPos.field_1350 - eyePos.field_1350;
        double distance = Math.sqrt(diffX * diffX + diffZ * diffZ);
        float yaw = (float)Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0f;
        double gravity = 0.03;
        double velocity = 1.5;
        double pitch = -Math.toDegrees(Math.atan2(diffY, distance));
        double compensation = distance * 0.5;
        pitch -= Math.min(compensation, 45.0);
        pitch = class_3532.method_15363((float)((float)pitch), (float)-90.0f, (float)90.0f);
        return new float[]{yaw, (float)pitch};
    }

    private float lerpAngle(float start, float end, float progress) {
        float diff = class_3532.method_15393((float)(end - start));
        return start + diff * progress;
    }
}
