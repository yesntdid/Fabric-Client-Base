package yesnt.did.clientbase.client.gui.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import yesnt.did.clientbase.client.gui.guis.hudeditor.elements.HudElementsBase;
import yesnt.did.clientbase.client.gui.guis.hudeditor.elements.HudCategoryElement;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement.HudCategory;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.modules.client.BaseClient;
import yesnt.did.clientbase.client.system.items.module.modules.client.HudEditor;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static yesnt.did.clientbase.core.Globals.mc;

public class HudScreen extends Screen {
    public static HudScreen INSTANCE = new HudScreen();

    int x = 0;
    int y = 0;
    int width = 90;
    int height = 16;
    int poseZ = 1;

    public List<HudCategoryElement> hudCategoryElements = new ArrayList<>();
    public List<HudElementsBase> hudElementsBases = new ArrayList<>();

    private HudScreen() {
        super(Component.literal("BaseGUI"));

        for (HudCategory hudCategory : HudCategory.values()) {
            hudCategoryElements.add(new HudCategoryElement(hudCategory,x,y,width,height,poseZ));
            x = x + 91;
            poseZ++;
        }
        /*for (HudElement hudElement : HudElementManager.INSTANCE.getElements()) {
            elementsBases.add(new ElementsBase(hudElement, ));
        }*/
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderLocking(graphics,mouseX,mouseY);
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.renderHud(graphics, mouseX, mouseY, delta);
        }
        for (HudElementsBase hudElementsBase : hudElementsBases) {
            hudElementsBase.render(graphics, mouseX, mouseY, delta);
        }
    }
    public void renderLocking(GuiGraphics graphics, int mouseX, int mouseY) {
        Color fillColor = new Color(172, 172, 172, 45);
        Color lineColor = new Color(172, 172, 172, 74);
        int lockDistance = HudEditor.lockDist.getValue();
        int scaledWidth = mc.getWindow().getGuiScaledWidth() - 1;
        int scaledHeight = mc.getWindow().getGuiScaledHeight() - 1;

        int widthLock = scaledWidth - lockDistance;
        int heightLock = scaledHeight - lockDistance;

        /// Top Locks
        // Left
        lockingRender(graphics, mouseX, mouseY, 0, 0, lockDistance, lockDistance, fillColor, lineColor);
        // Middle
        lockingRender(graphics, mouseX, mouseY, lockDistance, 0, widthLock, lockDistance, fillColor, lineColor);
        // Right
        lockingRender(graphics, mouseX, mouseY, widthLock, 0, scaledWidth, lockDistance, fillColor, lineColor);

        /// Left Lock
        // Middle
        lockingRender(graphics, mouseX, mouseY, 0, lockDistance, lockDistance, heightLock, fillColor, lineColor);

        /// Right Lock
        // Middle
        lockingRender(graphics, mouseX, mouseY, widthLock, lockDistance, scaledWidth, heightLock, fillColor, lineColor);

        /// Bottom Locks
        // Left
        lockingRender(graphics, mouseX, mouseY, 0, heightLock, lockDistance, scaledHeight, fillColor, lineColor);
        // Middle
        lockingRender(graphics, mouseX, mouseY, lockDistance, heightLock, widthLock, scaledHeight, fillColor, lineColor);
        // Right
        lockingRender(graphics, mouseX, mouseY, widthLock, heightLock, scaledWidth, scaledHeight, fillColor, lineColor);

        /// Quadrant Lines
        graphics.hLine(0, scaledWidth, scaledHeight / 2, lineColor.getRGB());
        graphics.vLine(scaledWidth / 2, 0, scaledHeight, lineColor.getRGB());

        //System.out.println("________Top________");
        //System.out.printf("[Left] X: %d, Y: %d, Width: %d, Height: %d\n", 0, 0, lockDistance, lockDistance);
        //System.out.printf("[Middle] X: %d, Y: %d, Width: %d, Height: %d\n", lockDistance, 0, scaledWidth - (lockDistance * 2), lockDistance);
        //System.out.printf("[Right] X: %d, Y: %d, Width: %d, Height: %d\n", scaledWidth - lockDistance, 0, lockDistance, lockDistance);
    }
    public void lockingRender(GuiGraphics graphics, int mouseX, int mouseY, int x, int y, int offsetX, int offsetY, Color fillColor, Color lineColor) {
        lockingFill(   graphics, mouseX, mouseY, x, y, offsetX, offsetY, fillColor);
        lockingOutline(graphics, mouseX, mouseY, x, y, offsetX, offsetY, lineColor);
    }
    public void lockingFill(GuiGraphics graphics, int mouseX, int mouseY, int x, int y, int offsetX, int offsetY, Color color) {
        graphics.fill(x, y, offsetX, offsetY, color.getRGB());
    }
    public void lockingOutline(GuiGraphics graphics, int mouseX, int mouseY, int x, int y, int offsetX, int offsetY, Color color) {
        graphics.hLine(x, offsetX, y, color.getRGB());
        graphics.hLine(x, offsetX, offsetY, color.getRGB());

        graphics.vLine(x, y, offsetY, color.getRGB());
        graphics.vLine(offsetX, y, offsetY, color.getRGB());
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.mouseClicked(mouseX, mouseY, button);
        }
        for (HudElementsBase hudElementsBase : hudElementsBases) {
            hudElementsBase.mouseClicked(mouseX, mouseY, button);
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.mouseReleased(mouseX, mouseY, button);
        }
        for (HudElementsBase hudElementsBase : hudElementsBases) {
            hudElementsBase.mouseReleased(mouseX, mouseY, button);
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }
    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double mouseX2, double mouseY2) {
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.mouseDragged(mouseX, mouseY, button, mouseX2, mouseY2);
        }
        for (HudElementsBase hudElementsBase : hudElementsBases) {
            hudElementsBase.mouseDragged(mouseX, mouseY, button, mouseX2, mouseY2);
        }
        return super.mouseDragged(mouseX, mouseY, button, mouseX2, mouseY2);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.y += (int) verticalAmount * 5;
            hudCategoryElement.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.keyPressed(keyCode, scanCode, modifiers);
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        for (HudCategoryElement hudCategoryElement : hudCategoryElements) {
            hudCategoryElement.keyReleased(keyCode, scanCode, modifiers);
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
