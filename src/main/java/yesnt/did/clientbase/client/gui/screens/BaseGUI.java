package yesnt.did.clientbase.client.gui.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.guis.clickgui.element.ModuleCategoryElement;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.Module.ModuleCategory;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.module.modules.client.BaseClient;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.util.ArrayList;
import java.util.List;

public class BaseGUI extends Screen {
    public static  BaseGUI INSTANCE = new BaseGUI();

    int x = 0;
    int y = 0;
    int width = 90;
    int height = 16;
    int poseZ = 1;

    public List<ModuleCategoryElement> moduleCategoryElements = new ArrayList<>();

    private BaseGUI() {
        super(Component.literal("BaseGUI"));

        for (ModuleCategory moduleCategory : ModuleCategory.values()) {
            moduleCategoryElements.add(new ModuleCategoryElement(moduleCategory,x,y,width,height,poseZ));
            x = x + 91;
            poseZ++;
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        for (ModuleCategoryElement element : moduleCategoryElements) {
            element.render(graphics, mouseX, mouseY, delta);
        }
    }
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (ModuleCategoryElement moduleCategoryElement : moduleCategoryElements) {
            moduleCategoryElement.mouseClicked(mouseX, mouseY, button);
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (ModuleCategoryElement moduleCategoryElement : moduleCategoryElements) {
            moduleCategoryElement.mouseReleased(mouseX, mouseY, button);
        }

        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double mouseX2, double mouseY2) {
        for (ModuleCategoryElement moduleCategoryElement : moduleCategoryElements) {
            moduleCategoryElement.mouseDragged(mouseX, mouseY, button, mouseX2, mouseY2);
        }
        return super.mouseDragged(mouseX, mouseY, button, mouseX2, mouseY2);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        for (ModuleCategoryElement moduleCategoryElement : moduleCategoryElements) {
            moduleCategoryElement.y += (int) verticalAmount * 5;
            moduleCategoryElement.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            for (ToggleableModule toggleableModule : ModuleManager.INSTANCE.getToggleableModules()) {
                if (toggleableModule instanceof BaseClient) {
                    toggleableModule.setEnabled(false);
                }
            }
        }

        for (ModuleCategoryElement moduleCategoryElement : moduleCategoryElements) {
            moduleCategoryElement.keyPressed(keyCode, scanCode, modifiers);
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        for (ModuleCategoryElement moduleCategoryElement : moduleCategoryElements) {
            moduleCategoryElement.keyReleased(keyCode, scanCode, modifiers);
        }
        return super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isPauseScreen() {
        for (Module module : ModuleManager.INSTANCE.getModules()) {
            if (module instanceof BaseClient baseClient) {
                return baseClient.isPauseScreen.getValue();
            }
        }
        return false;
    }
}
