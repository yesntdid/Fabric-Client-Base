package yesnt.did.clientbase.client.system.items.module.modules.baritone;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;

public class Settings extends Module {
    private final IBaritone primeBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
    private final baritone.api.Settings settings = BaritoneAPI.getSettings();
    private final BooleanSetting allowBreak = new BooleanSetting("AllowBreak", "Allow Break setting value.", false);

    public Settings() {
        super("Settings", "Settings for baritone.", ModuleCategory.BARITONE);

        allowBreak.onChange(() -> settings.allowBreak.value = allowBreak.getValue());

        registerSettings(
                allowBreak
        );
    }
}
