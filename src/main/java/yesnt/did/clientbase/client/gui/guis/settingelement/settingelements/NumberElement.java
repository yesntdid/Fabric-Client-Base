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
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;

import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class NumberElement extends SettingElement {
    NumberSetting<?> numberSetting;

    boolean dragging;
    double differance;

    public NumberElement(Setting<?> setting, Element supe) {
        super(setting, supe);
        numberSetting = (NumberSetting<?>) setting;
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
    private double roundToPlace(double value) {
        if (2 < 0) {
            return value;
        }

        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        differance = Math.min(width, Math.max(0, mouseX - x));
        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);
        int fillColor = fillColor(mouseX, mouseY).getRGB();
        int bgColor = bgColor(mouseX, mouseY).getRGB();

        String append = "";
        boolean hasSubs = !this.setting.subSettings.isEmpty();
        if (hasSubs) {
            if (extended) append = "  .";
            else append = "  ...";
        }

        String text = numberSetting.getDisplayName() + ": " + numberSetting.getDisplayValue() + append;
        int renderWidth = (int) (width * (numberSetting.getValue().doubleValue() - numberSetting.getMinimum().doubleValue()) / (numberSetting.getMaximum().doubleValue() - numberSetting.getMinimum().doubleValue()));

        graphics.fill(x, y, x + width, y + height, bgColor);
        graphics.fill(x, y, x + renderWidth, y + height, fillColor);
        graphics.drawCenteredString(mc.font, text, textX, textY, Color.white.getRGB());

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
                dragging = true;
                if (differance <= 0) {
                    numberSetting.setValue(numberSetting.getMinimum().doubleValue());
                } else {
                    numberSetting.setValue(roundToPlace(((differance / width) * (numberSetting.getMaximum().doubleValue() - numberSetting.getMinimum().doubleValue()) + numberSetting.getMinimum().doubleValue())));
                }
            }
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
    public void mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (dragging) {
            if (differance <= 0) {
                numberSetting.setValue(numberSetting.getMinimum().doubleValue());
            } else {
                numberSetting.setValue(roundToPlace(((differance / width) * (numberSetting.getMaximum().doubleValue() - numberSetting.getMinimum().doubleValue()) + numberSetting.getMinimum().doubleValue())));
            }
        }

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.mouseDragged(mouseX, mouseY, button, dragX, dragY);
            }
        }
    }
    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.mouseReleased(mouseX, mouseY, button);
            }
        }
    }
}
