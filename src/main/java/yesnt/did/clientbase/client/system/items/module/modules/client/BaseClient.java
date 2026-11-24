package yesnt.did.clientbase.client.system.items.module.modules.client;

import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.ClientBase;
import yesnt.did.clientbase.client.gui.guis.clickgui.element.ModuleCategoryElement;
import yesnt.did.clientbase.client.gui.guis.hudeditor.elements.HudCategoryElement;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NullSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;

public class BaseClient extends ToggleableModule {
    public NumberSetting<Integer> offsetX = new NumberSetting<>("OffsetX", "Offset for x alignment.", 5, 0, 10);
    public BooleanSetting isPauseScreen = new BooleanSetting("IsPauseScreen", "Should the GUI be a pause screen. (single player)", true);
    public BooleanSetting editorMode = new BooleanSetting("EditorMode", "Lets you edit the gui.", false);
    public static BooleanSetting keepEnabled = new BooleanSetting("KeepEnabled", "Should the module stay enabled upon hiding.", false);

    public BaseClient() {
        super("BaseClient", "Base Client Module.", ModuleCategory.CLIENT);

        bindSetting.setValue(GLFW.GLFW_KEY_RIGHT_SHIFT);

        editorMode.onChange(this::updateOffset);
        editorMode.registerSubSetting(keepEnabled);

        registerSettings(
                offsetX,
                isPauseScreen,
                editorMode
        );
    }

    @Override
    public void onEnable() {
        try {
            mc.setScreen(BaseGUI.INSTANCE);
        } catch (Exception e) {
            ClientBase.LOGGER.debug("HEEEEEEEEEEEEEEEEEELP");
            //throw new RuntimeException(e);
        }
        //FileUtils.INSTANCE.saveConfig();
    }

    @Override
    public void onDisable() {
        if (mc.screen instanceof BaseGUI) {
            mc.setScreen(null);
            //FileUtils.INSTANCE.saveConfig();
        }

    }

    public void updateOffset() {
        for (ModuleCategoryElement moduleCategoryElement : BaseGUI.INSTANCE.moduleCategoryElements) {
            moduleCategoryElement.inEditorMode = editorMode.getValue();
            moduleCategoryElement.updateOffsetY();
        }
        for (HudCategoryElement hudCategoryElement : HudScreen.INSTANCE.hudCategoryElements) {
            hudCategoryElement.inEditorMode = editorMode.getValue();
            hudCategoryElement.updateOffsetY();
        }
    }
}
