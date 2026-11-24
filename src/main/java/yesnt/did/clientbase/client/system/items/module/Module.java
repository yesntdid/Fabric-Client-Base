package yesnt.did.clientbase.client.system.items.module;

import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.client.system.items.Item;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement.HudCategory;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.core.Globals;

import java.util.ArrayList;
import java.util.List;

public class Module extends Item implements Globals {
    private ModuleCategory moduleCategory;
    private HudCategory hudCategory;

    //public RenderBoxUtils renderBoxUtils =  new RenderBoxUtils();

    public List<Setting<?>> settings = new ArrayList<>();

    public Module(@NotNull String name, String description, @NotNull ModuleCategory category) {
        this.name = name;
        this.displayname = name;
        this.description = description;
        this.moduleCategory = category;
    }
    public Module(@NotNull String name, String description, @NotNull HudCategory category) {
        this.name = name;
        this.displayname = name;
        this.description = description;
        this.hudCategory = category;
    }

    public List<Setting<?>> getSettings() {
        return settings;
    }

    public void registerSettings(Setting<?>... settings) {
        for (Setting<?> setting : settings) {
            this.settings.add(setting);
            setting.parent = this;
        }
    }

    public void onKeyPress() {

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

    public ModuleCategory getModuleCategory() {
        return moduleCategory;
    }
    public HudCategory getHudCategory() {
        return hudCategory;
    }
    public void setCategory(ModuleCategory category) {
        this.moduleCategory = category;
    }
    public void setCategory(HudCategory category) {
        this.hudCategory = category;
    }

    public enum ModuleCategory {
        CHAT("Chat"),
        COMBAT("Combat"),
        MOVEMENT("Movement"),
        MISC("Misc"),
        PLAYER("Player"),
        RENDER("Render"),
        WORLD("World"),
        CLIENT("Client"),
        BARITONE("Baritone");

        public final String categoryName;
        ModuleCategory(String name) {
            categoryName = name;
        }
        public String getName() {
            return categoryName;
        }
    }
    /*public enum HudCategory {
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
    }*/
}
