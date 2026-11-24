package yesnt.did.clientbase.client.system.items.module.modules.client;

import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

public class HudEditor extends ToggleableModule {
    public static NumberSetting<Integer> lockDist = new NumberSetting<>("LockDistance", "Distance away from wall a hud element should be to lock", 50, 0, 100);

    public HudEditor() {
        super("HudEditor", "Editor for various hud elements.", ModuleCategory.CLIENT);

        this.bindSetting.setValue(GLFW.GLFW_KEY_RIGHT_CONTROL);

        registerSettings(
                lockDist
        );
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

        mc.setScreen(HudScreen.INSTANCE);
    }
}
