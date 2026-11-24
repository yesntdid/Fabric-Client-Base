package yesnt.did.clientbase.client.system.items.module.modules.chat;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.ColorSetting;

public class another extends ToggleableModule {
    public another() {
        super("TestName", "description", ModuleCategory.CHAT);

        registerSettings(
                new BooleanSetting("boool", false),
                new BooleanSetting("beeb", true),
                new BooleanSetting("billy", true),
                new ColorSetting("yes", 1)
        );
    }
}
