package yesnt.did.clientbase.client.system.items.module.modules.world;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;

public class EndPortalFix extends ToggleableModule {
    public enum modes {Default, Rendered, FullBlock}
    public EnumSetting<modes> ePortalMode = new EnumSetting<>("Mode", "How to render end portal blocks.", modes.Rendered);
    
    public EndPortalFix() {
        super("EPortalFix", "Renders portal blocks fully.", ModuleCategory.WORLD);

        registerSettings(
                ePortalMode
        );
    }
}
