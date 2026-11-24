package yesnt.did.clientbase.client.system.items.module.modules.client;

import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;

public class WinScreen extends ToggleableModule {
    public WinScreen() {
        super("WinScreen", "", ModuleCategory.CLIENT);

        this.bindSetting.setValue(GLFW.GLFW_KEY_Z);
    }

    @Override
    public void onEnable() {
        //ToDo: figure out how the invincibility works
        mc.setScreen(new net.minecraft.client.gui.screens.WinScreen(true, this::say));
    }

    private void say() {
        mc.setScreen(null);
    }
}
