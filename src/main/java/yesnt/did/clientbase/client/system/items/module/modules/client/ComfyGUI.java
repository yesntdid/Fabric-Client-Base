package yesnt.did.clientbase.client.system.items.module.modules.client;

import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.gui.screens.ComfyScreen;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

public class ComfyGUI extends ToggleableModule {
    public ComfyGUI() {
        super("ComfyGUI", "To be used comfortably.", ModuleCategory.CLIENT);

        registerSettings();
    }

    @Override
    public void onEnable() {
        setEnabled(false);

        if (mc.screen instanceof BaseGUI) {
            for (Module module : ModuleManager.INSTANCE.getModulesInCategory(ModuleCategory.CLIENT)) {
                if (module instanceof BaseClient) {
                    ((BaseClient) module).setEnabled(false);
                }
            }
        }

        mc.setScreen(ComfyScreen.INSTANCE);
    }
}
