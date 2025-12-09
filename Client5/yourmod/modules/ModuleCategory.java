/*
 * Decompiled with CFR 0.152.
 */
package yourmod.modules;

public enum ModuleCategory {
    COMBAT("Combat", "\u2694"),
    MOVEMENT("Movement", "\u27a4"),
    RENDER("Render", "\ud83d\udc41"),
    PLAYER("Player", "\ud83d\udc64"),
    MISC("Misc", "\u2716");

    private final String displayName;
    private final String icon;

    private ModuleCategory(String displayName, String icon) {
        this.displayName = displayName;
        this.icon = icon;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getIcon() {
        return this.icon;
    }
}
