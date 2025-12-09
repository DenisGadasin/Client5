/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 *  net.minecraft.class_364
 *  net.minecraft.class_437
 */
package yourmod.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_437;
import yourmod.modules.ModuleCategory;
import yourmod.modules.movement.Speed;
import yourmod.ui.Panel;
import yourmod.utils.FriendManager;

public class ClickGuiScreen
extends class_437 {
    private final List<Panel> panels = new ArrayList<Panel>();
    private static final int PANEL_WIDTH = 140;
    private static final int PANEL_HEIGHT = 280;
    private boolean showFriendsWindow = false;
    private boolean showSpeedWindow = false;
    private class_342 friendInput;
    private String statusMessage = "";
    private long statusTime = 0L;

    public ClickGuiScreen() {
        super((class_2561)class_2561.method_43470((String)"FaeroClient"));
        ModuleCategory[] categories = ModuleCategory.values();
        int startX = 20;
        int startY = 30;
        for (int i = 0; i < categories.length; ++i) {
            int panelX = startX + 150 * i;
            this.panels.add(new Panel(categories[i], panelX, startY, 140, 280, this));
        }
    }

    protected void method_25426() {
        super.method_25426();
        this.friendInput = new class_342(this.field_22793, this.field_22789 / 2 - 80, this.field_22790 / 2, 160, 20, (class_2561)class_2561.method_43470((String)"Friend name"));
        this.friendInput.method_1880(16);
        this.method_37063((class_364)this.friendInput);
        this.friendInput.field_22764 = false;
    }

    public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
        this.method_25420(ctx);
        for (Panel panel : this.panels) {
            panel.render(ctx, mouseX, mouseY);
        }
        super.method_25394(ctx, mouseX, mouseY, delta);
        String title = "FaeroClient 4.0 - Right Shift to close";
        int titleWidth = this.field_22793.method_1727(title);
        ctx.method_51433(this.field_22793, title, (this.field_22789 - titleWidth) / 2, 10, -3355444, true);
        if (this.showFriendsWindow) {
            this.renderFriendsWindow(ctx, mouseX, mouseY);
        }
        if (this.showSpeedWindow) {
            this.renderSpeedWindow(ctx, mouseX, mouseY);
        }
    }

    private void renderFriendsWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 100;
        int wY = this.field_22790 / 2 - 80;
        int wW = 200;
        int wH = 180;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9741419, -11911047);
        ctx.method_51433(this.field_22793, "Friends List", wX + 8, wY + 7, -29696, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        this.friendInput.method_46421(wX + 10);
        this.friendInput.method_46419(wY + 28);
        this.friendInput.method_25358(wW - 20);
        this.friendInput.field_22764 = true;
        int btnY = wY + 55;
        boolean addHovered = mouseX >= wX + 10 && mouseX <= wX + 70 && mouseY >= btnY && mouseY <= btnY + 18;
        ctx.method_25294(wX + 10, btnY, wX + 70, btnY + 18, addHovered ? -11900102 : -12953046);
        ctx.method_51433(this.field_22793, "Add", wX + 30, btnY + 5, -11141291, false);
        boolean rmHovered = mouseX >= wX + wW - 70 && mouseX <= wX + wW - 10 && mouseY >= btnY && mouseY <= btnY + 18;
        ctx.method_25294(wX + wW - 70, btnY, wX + wW - 10, btnY + 18, rmHovered ? -9749958 : -10868182);
        ctx.method_51433(this.field_22793, "Remove", wX + wW - 60, btnY + 5, -43691, false);
        if (System.currentTimeMillis() - this.statusTime < 2000L) {
            ctx.method_51433(this.field_22793, this.statusMessage, wX + 10, wY + 78, -171, false);
        }
        ctx.method_51433(this.field_22793, "Current friends:", wX + 10, wY + 95, -5592406, false);
        Set<String> friends = FriendManager.getFriends();
        int friendY = wY + 108;
        for (String friend : friends) {
            if (friendY >= wY + wH - 15) continue;
            ctx.method_51433(this.field_22793, "- " + friend, wX + 15, friendY, -7820596, false);
            friendY += 12;
        }
        if (friends.isEmpty()) {
            ctx.method_51433(this.field_22793, "No friends added", wX + 15, friendY, -10066330, false);
        }
    }

    private void renderSpeedWindow(class_332 ctx, int mouseX, int mouseY) {
        int wX = this.field_22789 / 2 - 100;
        int wY = this.field_22790 / 2 - 50;
        int wW = 200;
        int wH = 100;
        ctx.method_25294(wX, wY, wX + wW, wY + wH, -300279250);
        ctx.method_25296(wX, wY, wX + wW, wY + 22, -9741419, -11911047);
        ctx.method_51433(this.field_22793, "Speed Settings", wX + 8, wY + 7, -29696, false);
        boolean closeHovered = mouseX >= wX + wW - 18 && mouseX <= wX + wW - 4 && mouseY >= wY + 3 && mouseY <= wY + 17;
        ctx.method_51433(this.field_22793, "X", wX + wW - 14, wY + 6, closeHovered ? -43691 : -5592406, false);
        int sliderX = wX + 20;
        int sliderY = wY + 50;
        int sliderW = wW - 40;
        int sliderH = 8;
        ctx.method_25294(sliderX, sliderY, sliderX + sliderW, sliderY + sliderH, -13421739);
        float speedPercent = (Speed.getSpeed() - 1.0f) / 4.0f;
        int fillWidth = (int)((float)sliderW * speedPercent);
        ctx.method_25294(sliderX, sliderY, sliderX + fillWidth, sliderY + sliderH, -29696);
        int handleX = sliderX + fillWidth - 3;
        ctx.method_25294(handleX, sliderY - 2, handleX + 6, sliderY + sliderH + 2, -1);
        String speedText = String.format("Speed: %.1fx", Float.valueOf(Speed.getSpeed()));
        int textWidth = this.field_22793.method_1727(speedText);
        ctx.method_51433(this.field_22793, speedText, wX + (wW - textWidth) / 2, wY + 32, -1, false);
        ctx.method_51433(this.field_22793, "Click slider to adjust", wX + 10, wY + wH - 18, -10066330, false);
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        int wW;
        int wY;
        int wX;
        if (this.showFriendsWindow) {
            wX = this.field_22789 / 2 - 100;
            wY = this.field_22790 / 2 - 80;
            wW = 200;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showFriendsWindow = false;
                this.friendInput.field_22764 = false;
                return true;
            }
            int btnY = wY + 55;
            if (mouseX >= (double)(wX + 10) && mouseX <= (double)(wX + 70) && mouseY >= (double)btnY && mouseY <= (double)(btnY + 18)) {
                String name = this.friendInput.method_1882().trim();
                if (!name.isEmpty()) {
                    FriendManager.addFriend(name);
                    this.statusMessage = "Added: " + name;
                    this.statusTime = System.currentTimeMillis();
                    this.friendInput.method_1852("");
                }
                return true;
            }
            if (mouseX >= (double)(wX + wW - 70) && mouseX <= (double)(wX + wW - 10) && mouseY >= (double)btnY && mouseY <= (double)(btnY + 18)) {
                String name = this.friendInput.method_1882().trim();
                if (!name.isEmpty()) {
                    FriendManager.removeFriend(name);
                    this.statusMessage = "Removed: " + name;
                    this.statusTime = System.currentTimeMillis();
                    this.friendInput.method_1852("");
                }
                return true;
            }
        }
        if (this.showSpeedWindow) {
            wX = this.field_22789 / 2 - 100;
            wY = this.field_22790 / 2 - 50;
            wW = 200;
            if (mouseX >= (double)(wX + wW - 18) && mouseX <= (double)(wX + wW - 4) && mouseY >= (double)(wY + 3) && mouseY <= (double)(wY + 17)) {
                this.showSpeedWindow = false;
                return true;
            }
            int sliderX = wX + 20;
            int sliderY = wY + 50;
            int sliderW = wW - 40;
            int sliderH = 8;
            if (mouseX >= (double)sliderX && mouseX <= (double)(sliderX + sliderW) && mouseY >= (double)(sliderY - 5) && mouseY <= (double)(sliderY + sliderH + 5)) {
                float percent = (float)(mouseX - (double)sliderX) / (float)sliderW;
                float newSpeed = 1.0f + percent * 4.0f;
                Speed.setSpeed(newSpeed);
                return true;
            }
        }
        for (Panel panel : this.panels) {
            if (!panel.mouseClicked(mouseX, mouseY, button)) continue;
            return true;
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    public boolean method_25403(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (this.showSpeedWindow) {
            int wX = this.field_22789 / 2 - 100;
            int wY = this.field_22790 / 2 - 50;
            int wW = 200;
            int sliderX = wX + 20;
            int sliderY = wY + 50;
            int sliderW = wW - 40;
            int sliderH = 8;
            if (mouseX >= (double)sliderX && mouseX <= (double)(sliderX + sliderW) && mouseY >= (double)(sliderY - 10) && mouseY <= (double)(sliderY + sliderH + 10)) {
                float percent = (float)Math.max(0.0, Math.min(1.0, (mouseX - (double)sliderX) / (double)sliderW));
                float newSpeed = 1.0f + percent * 4.0f;
                Speed.setSpeed(newSpeed);
                return true;
            }
        }
        for (Panel panel : this.panels) {
            if (!panel.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) continue;
            return true;
        }
        return super.method_25403(mouseX, mouseY, button, deltaX, deltaY);
    }

    public boolean method_25406(double mouseX, double mouseY, int button) {
        for (Panel panel : this.panels) {
            panel.mouseReleased(mouseX, mouseY, button);
        }
        return super.method_25406(mouseX, mouseY, button);
    }

    public boolean method_25401(double mouseX, double mouseY, double amount) {
        for (Panel panel : this.panels) {
            if (!panel.mouseScrolled(mouseX, mouseY, amount)) continue;
            return true;
        }
        return super.method_25401(mouseX, mouseY, amount);
    }

    public void openFriendsWindow() {
        this.showFriendsWindow = true;
        this.showSpeedWindow = false;
    }

    public void openSpeedWindow() {
        this.showSpeedWindow = true;
        this.showFriendsWindow = false;
    }

    public boolean method_25421() {
        return false;
    }
}
