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
import yesnt.did.clientbase.client.system.items.setting.settings.StringSetting;

import java.awt.*;

public class StringElement extends SettingElement {
    StringSetting stringSetting;

    boolean listening;

    public StringElement(Setting<?> setting, Element supe) {
        super(setting, supe);
        stringSetting = (StringSetting) setting;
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
    public Color bgColor(double mouseX, double mouseY) {
        Color fillColor;
        boolean hovered = isHovered(mouseX, mouseY);

        if (hovered) {
            fillColor = disabledHoverColor;
        } else {
            fillColor = disabledColor;
        }

        return fillColor;
    }
    public void removeLast() {
        int stringLength = stringSetting.getValue().length();

        if (stringLength > 0) {
            String newValue = stringSetting.getValue().substring(0, stringLength - 1);
            stringSetting.setValue(newValue);
        } else {
            stringSetting.setValue("");
        }


    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);
        int fillColor = fillColor(mouseX, mouseY).getRGB();
        int bgColor = bgColor(mouseX, mouseY).getRGB();
        boolean multiChoice = stringSetting.getListSize() > 1;

        String append = "";
        boolean hasSubs = !this.setting.subSettings.isEmpty();
        if (hasSubs) {
            if (extended) append = "  .";
            else append = "  ...";
        }

        graphics.fill(x, y, x + width, y + height, multiChoice? fillColor:bgColor);
        graphics.drawCenteredString(
                mc.font,
                stringSetting.getName() + ": " + stringSetting.getValue() + append,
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
            listening = button == GLFW.GLFW_MOUSE_BUTTON_1 && stringSetting.getListSize() == 1;

            if (button == GLFW.GLFW_MOUSE_BUTTON_2) {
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
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        if (listening) {
            if (keyCode >= 48 && keyCode <= 59 || keyCode >= 65 && keyCode <= 90 || keyCode == 32) {
                String addition = keyCode == 32 ?
                        " " :
                        GLFW.glfwGetKeyName(keyCode, 0);
                stringSetting.setValue(stringSetting.getValue() + addition);
            } else if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
                removeLast();
            }
        }

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }
}
