package yesnt.did.clientbase.client.system.items.module.modules.movement;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;

public class InventoryMove extends ToggleableModule {

    public BooleanSetting crouch = new BooleanSetting("Crouch", "Should allow jumping.", false);
    public BooleanSetting textEdits = new BooleanSetting("TextEditScreens", "Allows movement in text edit screens.", false);
    public BooleanSetting inventory = new BooleanSetting("Inventory", "Allow move in inventory.", true);
    public BooleanSetting gui = new BooleanSetting("GUI", "Allow move in GUI.", true);
    public BooleanSetting menus = new BooleanSetting("Menus", "Allow move in menus.", false);
    public BooleanSetting containers = new BooleanSetting("Container", "Allow move in containers.", false);
    public BooleanSetting chat = new BooleanSetting("Chat", "Allow move in chat.", false);

    public InventoryMove() {
        super("InventoryMove", "Allows you to move in different ui's.", ModuleCategory.MOVEMENT);

        registerSettings(
                crouch,
                inventory,
                gui,
                menus,
                containers,
                chat,
                textEdits
        );
    }


}
