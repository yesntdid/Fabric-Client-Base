package yesnt.did.clientbase.client.system.items.module.modules.world;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;

public class InventoryPause extends ToggleableModule {
    public BooleanSetting comfyInventory = new BooleanSetting("ComfyInventory", "I like it.", false);

    public InventoryPause() {
        super("InventoryPause", "Makes your inventory a pause screen. (Only works in single player, non LAN, worlds)", ModuleCategory.WORLD);

        registerSettings(comfyInventory);
    }
}
