package yesnt.did.clientbase.client.system.items.module.modules.client;

import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;

public class AutoSave extends Module {
    public static NumberSetting<Integer> interval = new NumberSetting<>("Interval", "Delay between saving. (in minutes)", 3,1,20);

    public AutoSave() {
        super("AutoSave", "Config auto save.", ModuleCategory.CLIENT);

        registerSettings(interval);
    }
}
