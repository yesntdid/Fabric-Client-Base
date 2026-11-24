package yesnt.did.clientbase.client.gui.guis.settingelement.settingelements;

import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.guis.Element;
import yesnt.did.clientbase.client.gui.guis.clickgui.element.ModuleCategoryElement;
import yesnt.did.clientbase.client.gui.guis.hudeditor.elements.HudCategoryElement;
import yesnt.did.clientbase.client.gui.guis.settingelement.SettingElement;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;

import java.awt.*;

public class EnumElement extends SettingElement {
    EnumSetting<?> enumSetting;
    public EnumElement(Setting<?> setting, Element supe) {
        super(setting, supe);
        enumSetting = (EnumSetting<?>) setting;
    }

    public Color fillColor(double mouseX, double mouseY) {
        Color fillColor;
        boolean hovered = isHovered(mouseX, mouseY);

        if (hovered) {
            fillColor = enabledHoverColor;
        } else {
            fillColor = enabledColor;
        }

        return fillColor;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);
        int fillColor = fillColor(mouseX, mouseY).getRGB();

        String append = "";
        boolean hasSubs = !this.setting.subSettings.isEmpty();
        if (hasSubs) {
            if (extended) append = "  .";
            else append = "  ...";
        }

        graphics.fill(x, y, x + width, y + height, fillColor);
        graphics.drawCenteredString(
                mc.font,
                enumSetting.getName() + ": " + enumSetting.getDisplayValue() + append,
                textX,
                textY,
                Color.white.getRGB()
        );

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.render(graphics, mouseX, mouseY, delta);
            }
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button) {
        if (isHovered(mouseX, mouseY)) {
            playClickSound();

            if (button == GLFW.GLFW_MOUSE_BUTTON_1) {
                enumSetting.cycleRight();
            } else if (button == GLFW.GLFW_MOUSE_BUTTON_2) {
                enumSetting.cycleLeft();
                toggleExtend();
                for (ModuleCategoryElement moduleCategoryElement : BaseGUI.INSTANCE.moduleCategoryElements) {
                    moduleCategoryElement.updateOffsetY();
                }
                for (HudCategoryElement hudCategoryElement : HudScreen.INSTANCE.hudCategoryElements) {
                    hudCategoryElement.updateOffsetY();
                }
            }
        }

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
}
