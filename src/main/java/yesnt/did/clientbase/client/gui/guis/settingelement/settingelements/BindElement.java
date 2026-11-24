package yesnt.did.clientbase.client.gui.guis.settingelement.settingelements;

import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.guis.Element;
import yesnt.did.clientbase.client.gui.guis.clickgui.element.ModuleCategoryElement;
import yesnt.did.clientbase.client.gui.guis.hudeditor.elements.HudCategoryElement;
import yesnt.did.clientbase.client.gui.guis.settingelement.SettingElement;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.BindSetting;
import yesnt.did.clientbase.client.system.manager.HudElementManager;

import java.awt.*;

import static org.lwjgl.glfw.GLFW.*;

public class BindElement extends SettingElement {
    BindSetting bindSetting;

    boolean listening;

    public BindElement(Setting<?> setting, Element supe) {
        super(setting, supe);
        bindSetting = (BindSetting) setting;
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

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        graphics.fill(
                x,
                y,
                x+width,
                y+height,
                bgColor(mouseX,mouseY).getRGB()
        );

        int keyBind = bindSetting.getValue();
        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);
        String keyName = GLFW.glfwGetKeyName(keyBind, 1);

        if (keyName == null) {
            // Fallback for known key codes
            switch (keyBind) {
                case GLFW_KEY_ENTER -> keyName = "Enter";
                case GLFW_KEY_BACKSPACE -> keyName = "Backspace";
                case GLFW_KEY_RIGHT_SHIFT -> keyName = "RShift";
                case GLFW_KEY_LEFT_SHIFT -> keyName = "LShift";
                case GLFW_KEY_RIGHT_ALT -> keyName = "RAlt";
                case GLFW_KEY_LEFT_ALT -> keyName = "LAlt";
                case GLFW_KEY_RIGHT_CONTROL -> keyName = "RCtrl";
                case GLFW_KEY_LEFT_CONTROL -> keyName = "LCtrl";
                case GLFW_KEY_TAB -> keyName = "Tab";
                case GLFW_KEY_UP -> keyName = "Up";
                case GLFW_KEY_DOWN -> keyName = "Down";
                case GLFW_KEY_LEFT -> keyName = "Left";
                case GLFW_KEY_RIGHT -> keyName = "Right";
                case GLFW_KEY_CAPS_LOCK -> keyName = "CapsLk";
                case GLFW_KEY_INSERT -> keyName = "Insert";
                case GLFW_KEY_NUM_LOCK -> keyName = "NumLock";
                default -> keyName = "NONE";
            }
        }

        String append = "";
        boolean hasSubs = !this.setting.subSettings.isEmpty();
        if (hasSubs) {
            if (extended) append = "  .";
            else append = "  ...";
        }

        String text = listening ?
                "Listening..." :
                keyBind == -2 ?
                        bindSetting.getName() + ": NONE" + append :
                        bindSetting.getName() + ": " + keyName.toUpperCase() + append;



        graphics.drawCenteredString(
                mc.font,
                text,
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
            listening = button == GLFW.GLFW_MOUSE_BUTTON_1;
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
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        if (listening) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE) {
                bindSetting.setValue(0);
            } else {
                bindSetting.setValue(keyCode);
            }
            listening = false;
        }

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }
}
