package yesnt.did.clientbase.client.system.items.module.modules.render;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;

public class BossBar extends ToggleableModule {
    public enum colors {Pink, Blue, Red, Green, Yellow, Purple, White}
    public enum modes {Normal, Stack, Hide}

    public EnumSetting<modes> mode = new EnumSetting<>("Mode", "Mode for rendering boss bars.", modes.Normal);
    public EnumSetting<colors> dragonColor = new EnumSetting<>("DragonColor", "Dragon boss bar color.", colors.Pink);
    public EnumSetting<colors> witherColor = new EnumSetting<>("WitherColor", "Wither boss bar color.", colors.Purple);
    public static BooleanSetting limit = new BooleanSetting("NoLimit", "Removes Limit of how many boss bars are shown.", false);

    public BossBar() {
        super("BossBar", "Lets you adjust boss bars as you like.", ModuleCategory.RENDER);

        registerSettings(
                mode,
                dragonColor,
                witherColor,
                limit
        );
    }
}
