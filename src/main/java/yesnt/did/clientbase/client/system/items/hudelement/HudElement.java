package yesnt.did.clientbase.client.system.items.hudelement;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.ClientBase;
import yesnt.did.clientbase.client.system.items.Item;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.core.Globals;
import yesnt.did.clientbase.core.util.utils.EnumUtils;

import java.util.ArrayList;
import java.util.List;

public class HudElement extends Item implements Globals {

    private String name;
    private String displayname;
    private String description;
    private HudCategory category;
    private boolean enabled;
    public boolean hiddenGui;
    public boolean dragging = false;
    public enum lockTypes {topLeft, topMiddle, topRight, middleLeft, middleRight, bottomLeft, bottomMiddle, bottomRight, none}
    //public EnumSetting<lockTypes> lockType = new EnumSetting<>("", lockTypes.none);
    public EnumUtils<lockTypes> lockType = new EnumUtils<>(lockTypes.none);
    public int width;
    public int height;
    public int x;
    public int y;

    private final List<Setting<?>> settings = new ArrayList<>();

    public HudElement(@NotNull String name, String description, @NotNull HudCategory category) {
        this.name = name;
        this.displayname = name;
        this.description = description;
        this.category = category;

        this.x = 200;
        this.y = 200;
    }

    public void onEnable() {
        //todo: hud elements, dif element types, fix font crash (font is null)
    }
    public void onDisable() {
    }

    public void onRender(GuiGraphics graphics, DeltaTracker deltaTracker) {
    }

    public List<Setting<?>> getSettings() {
        return settings;
    }
    /*public void registerSetting(Setting<?> setting) {
        this.settings.add(setting);
        setting.parent = this;
    }*/
    public void registerSettings(Setting<?>... settings) {
        for (Setting<?> setting : settings) {
            this.settings.add(setting);
            setting.parent = this;
        }
    }

    public void toggle() {
        enabled = !enabled;

        onToggle(enabled);
    }

    public void onToggle(boolean enabled) {
        if (mc.player != null && mc.level != null) {
            if (enabled) onEnable();
            else onDisable();
        }
    }
    public boolean enabled() {
        return enabled;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;

        if (ClientBase.INSTANCE.initialized) {
            if (mc.player != null && mc.level != null) {
                if (enabled) onEnable();
                else onDisable();
            }
        }
    }

    public void onKeyPress() {

    }

    public void checkPos() {
        int scaledWidth = mc.getWindow().getGuiScaledWidth() - 1;
        int scaledHeight = mc.getWindow().getGuiScaledHeight() - 1;

        switch (lockType.getValue()) {
            case lockTypes.topLeft -> {
                x = 0;
                y = 0;
            }
            case lockTypes.topMiddle -> {
                y = 0;
            }
            case lockTypes.topRight -> {
                x = scaledWidth - width;
                y = 0;
            }
            case lockTypes.bottomLeft -> {
                x = 0;
                y = scaledHeight - height;
            }
            case lockTypes.bottomMiddle -> {
                y = scaledHeight - height;
            }
            case lockTypes.bottomRight -> {
                x = scaledWidth - width;
                y = scaledHeight - height;
            }
            case middleLeft ->  {
                x = 0;
            }
            case middleRight -> {
                x = scaledWidth - width;
            }
        }
    }

    public void sendChat(String message) {
        assert mc.getConnection() != null;
        mc.getConnection().sendChat(message);
    }
    public void sendCommand(String command) {
        assert mc.getConnection() != null;
        mc.getConnection().sendCommand(command);
    }
    public void sendUnsignedCommand(String unsignedCommand) {
        assert mc.getConnection() != null;
        mc.getConnection().sendUnsignedCommand(unsignedCommand);
    }

    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDisplayname() {
        return displayname;
    }
    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }
    public String getDescription() {
        return this.description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public HudCategory getCategory() {
        return category;
    }
    public void setCategory(HudCategory category) {
        this.category = category;
    }
    public int getWidth() {
        return width;
    }
    public void setWidth(int width) {
        this.width = width;
    }
    public int getHeight() {
        return height;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }

    public enum HudCategory {
        COMBAT("Combat"),
        MISC("Misc"),
        PLAYER("Player");

        public final String categoryName;
        HudCategory(String name) {
            categoryName = name;
        }
        public String getName() {
            return categoryName;
        }
    }
}
