package yesnt.did.clientbase.client.system.items.module;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import org.jetbrains.annotations.NotNull;

import yesnt.did.clientbase.ClientBase;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.BindSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.BindSetting.Key;

public class ToggleableModule extends Module {

    private boolean enabled;

    public BindSetting bindSetting = new BindSetting("Bind", "Module KeyBind", Key.NONE);

    public ToggleableModule(@NotNull String name, String description, @NotNull ModuleCategory category) {
        super(name, description, category);
    }

    public void onEnable() {
    }
    public void onDisable() {
    }

    @Override
    public void registerSettings(Setting<?>... settings) {
        for (Setting<?> setting : settings) {
            this.settings.add(setting);
            setting.parent = this;
        }
        this.settings.add(bindSetting);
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
}
