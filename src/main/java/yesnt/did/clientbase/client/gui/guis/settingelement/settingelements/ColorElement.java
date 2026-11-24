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
import yesnt.did.clientbase.client.system.items.setting.settings.ColorSetting;

import java.awt.*;

public class ColorElement extends SettingElement {
    ColorSetting colorSetting;

    private boolean listeningRed;
    private boolean listeningGreen;
    private boolean listeningBlue;
    private boolean listeningAlpha;
    private int slide;
    private int valueRed;
    private String valueRedString;
    private int valueGreen;
    private String valueGreenString;
    private int valueBlue;
    private String valueBlueString;
    private int valueAlpha;
    private String valueAlphaString;

    private final int colorX = 9, colorY = 3, colorWidth = 19, colorHeight = 9;
    private final Color listeningColor = new Color(255, 255, 255);

    public ColorElement(Setting<?> setting, Element supe) {
        super(setting, supe);
        colorSetting = (ColorSetting) setting;

        listeningRed = false;
        listeningGreen = false;
        listeningBlue = false;
        listeningAlpha = false;
        slide = 0;
        valueRed = colorSetting.getRed();
        valueRedString = String.valueOf(colorSetting.getRed());
        valueGreen = colorSetting.getGreen();
        valueGreenString =String.valueOf(colorSetting.getGreen());
        valueBlue = colorSetting.getBlue();
        valueBlueString = String.valueOf(colorSetting.getBlue());
        valueAlpha = colorSetting.getAlpha();
        valueAlphaString = String.valueOf(colorSetting.getAlpha());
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
    public void incrementSlide() {
        if (slide < 2) slide++;
        else slide = 0;
    }
    public void listening(boolean red, boolean green, boolean blue, boolean alpha) {
        listeningRed = red;
        listeningGreen = green;
        listeningBlue = blue;
        listeningAlpha = alpha;
    }
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY) {
        int fillColor = fillColor(mouseX, mouseY).getRGB();

        if (slide == 0) {
            graphics.fill(x, y, x + width - 11, y + height, fillColor);
            graphics.fill(x + width - 12, y, x + width, y + 3, fillColor);
            graphics.fill(x + width - 12, y + height - 3, x + width, y + height, fillColor);
            graphics.fill(x + width - 1, y + 1, x + width, y + height - 1, fillColor);
            graphics.fill(x + width - 11, y + 3, x + width - 1, y + height - 3, colorSetting.getNumberValue());
        } else {
            graphics.fill(x, y, x + width, y + height, fillColor);
        }
    }
    public void slide0(GuiGraphics graphics, int textX, int textY) {
        String append = "";
        boolean hasSubs = !this.setting.subSettings.isEmpty();
        if (hasSubs) {
            if (extended) append = "  .";
            else append = "  ...";
        }
        graphics.drawCenteredString(
                mc.font,
                colorSetting.getName() + append,
                textX,
                textY,
                Color.white.getRGB()

        );
    }
    public void slide1(GuiGraphics graphics, int textY) {
        drawTextBox(graphics, colorX, colorY, colorWidth, colorHeight, listeningRed, listeningColor, colorSetting.getColorValue());
        graphics.drawString(
                mc.font,
                "R:",
                x + 1,
                textY,
                Color.white.getRGB()

        );
        graphics.drawString(
                mc.font,
                colorSetting.getDisplayValueRed(),
                x + 10,
                textY,
                Color.white.getRGB()

        );

        drawTextBox(graphics, colorX + 30, colorY, colorWidth, colorHeight, listeningGreen, listeningColor, colorSetting.getColorValue());
        graphics.drawString(
                mc.font,
                "G:",
                x + 31,
                textY,
                Color.white.getRGB()

        );
        graphics.drawString(
                mc.font,
                colorSetting.getDisplayValueGreen(),
                x + 40,
                textY,
                Color.white.getRGB()

        );

        drawTextBox(graphics, colorX + 60, colorY, colorWidth, colorHeight, listeningBlue, listeningColor, colorSetting.getColorValue());
        graphics.drawString(
                mc.font,
                "B:",
                x + 61,
                textY,
                Color.white.getRGB()

        );
        graphics.drawString(
                mc.font,
                colorSetting.getDisplayValueBlue(),
                x + 70,
                textY,
                Color.white.getRGB()

        );
    }
    public void slide2(GuiGraphics graphics, int textY) {
        drawTextBox(graphics, colorX, colorY, colorWidth, colorHeight, listeningAlpha, listeningColor, colorSetting.getColorValue());
        graphics.drawString(
                mc.font,
                "A:",
                x + 1,
                textY,
                Color.white.getRGB()

        );
        graphics.drawString(
                mc.font,
                colorSetting.getDisplayValueAlpha(),
                x + 10,
                textY,
                Color.white.getRGB()

        );
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);

        renderBackground(graphics, mouseX, mouseY);
        switch (slide) {
            case 0 -> slide0(graphics, textX, textY);
            case 1 -> slide1(graphics, textY);
            case 2 -> slide2(graphics, textY);
        }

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

            if (button == GLFW.GLFW_MOUSE_BUTTON_2) {
                incrementSlide();
                listening(false, false, false, false);
                toggleExtend();
                for (ModuleCategoryElement moduleCategoryElement : BaseGUI.INSTANCE.moduleCategoryElements) {
                    moduleCategoryElement.updateOffsetY();
                }
                for (HudCategoryElement hudCategoryElement : HudScreen.INSTANCE.hudCategoryElements) {
                    hudCategoryElement.updateOffsetY();
                }
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_1) {
                if (slide == 1) {
                    if (isHoveredRed(mouseX, mouseY)) {
                        listening(true, false, false, false);
                    } else if (isHoveredGreen(mouseX, mouseY)) {
                        listening(false, true, false, false);
                    } else if (isHoveredBlue(mouseX, mouseY)) {
                        listening(false, false, true, false);
                    }
                } else if (slide == 2) {
                    if (isHoveredAlpha(mouseX, mouseY)) {
                        listening(false, false, false, true);
                    }
                }
            }
        } else {
            slide = 0;
        }

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        if (listeningRed) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE || keyCode == GLFW.GLFW_KEY_ENTER) {
                listeningRed = false;
            } else if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
                valueRed = Integer.parseInt(removeLastRed());
            } else {
                if (keyCode >= 48 && keyCode <= 57 && valueRedString.length() <= 3) {
                    String num = String.valueOf(keyCode - 48);

                    valueRed = Integer.parseInt(addLastRed(num));
                }
            }
            if (valueRed < 0) {
                valueRed = 0;
                valueRedString = "0";
            }
            if (valueRed > 255) {
                valueRed = 255;
                valueRedString = "255";
            }
        } else if (listeningGreen) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE || keyCode == GLFW.GLFW_KEY_ENTER) {
                listeningGreen = false;
            } else if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
                valueGreen = Integer.parseInt(removeLastGreen());
            } else {
                if (keyCode >= 48 && keyCode <= 57 && valueGreenString.length() <= 3) {
                    String num = String.valueOf(keyCode - 48);

                    valueGreen = Integer.parseInt(addLastGreen(num));
                }
            }
            if (valueGreen < 0) {
                valueGreen = 0;
                valueGreenString = "0";
            }
            if (valueGreen > 255) {
                valueGreen = 255;
                valueGreenString = "255";
            }
        } else if (listeningBlue) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE || keyCode == GLFW.GLFW_KEY_ENTER) {
                listeningBlue = false;
            } else if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
                valueBlue = Integer.parseInt(removeLastBlue());
            } else {
                if (keyCode >= 48 && keyCode <= 57 && valueBlueString.length() <= 3) {
                    String num = String.valueOf(keyCode - 48);

                    valueBlue = Integer.parseInt(addLastBlue(num));
                }
            }
            if (valueBlue < 0) {
                valueBlue = 0;
                valueBlueString = "0";
            }
            if (valueBlue > 255) {
                valueBlue = 255;
                valueBlueString = "255";
            }
        } else if (listeningAlpha) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_DELETE || keyCode == GLFW.GLFW_KEY_ENTER) {
                listeningAlpha = false;
            } else if (keyCode == GLFW.GLFW_KEY_BACKSPACE) {
                valueAlpha = Integer.parseInt(removeLastAlpha());
            } else {
                if (keyCode >= 48 && keyCode <= 57 && valueAlphaString.length() <= 3) {
                    String num = String.valueOf(keyCode - 48);

                    valueAlpha = Integer.parseInt(addLastAlpha(num));
                }
            }
            if (valueAlpha < 0) {
                valueAlpha = 0;
                valueAlphaString = "0";
            }
            if (valueAlpha > 255) {
                valueAlpha = 255;
                valueAlphaString = "255";
            }
        }

        colorSetting.setRed(valueRed);
        colorSetting.setGreen(valueGreen);
        colorSetting.setBlue(valueBlue);
        colorSetting.setAlpha(valueAlpha);

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }

    public void mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int vert = (int) verticalAmount;
        if (isHoveredRed(mouseX, mouseY) && listeningRed) {
            if (colorSetting.getRed() + vert < 0) {
                colorSetting.setRed(0);
            } else colorSetting.setRed(Math.min(colorSetting.getRed() + vert, 255));
        } else if (isHoveredGreen(mouseX, mouseY) && listeningGreen) {
            if (colorSetting.getGreen() + vert < 0) {
                colorSetting.setGreen(0);
            } else colorSetting.setGreen(Math.min(colorSetting.getGreen() + vert, 255));
        } else if (isHoveredBlue(mouseX, mouseY) && listeningBlue) {
            if (colorSetting.getBlue() + vert < 0) {
                colorSetting.setBlue(0);
            } else colorSetting.setBlue(Math.min(colorSetting.getBlue() + vert, 255));
        } else if (isHoveredAlpha(mouseX, mouseY) && listeningAlpha) {
            if (colorSetting.getAlpha() + vert < 0) {
                colorSetting.setAlpha(0);
            } else colorSetting.setAlpha(Math.min(colorSetting.getAlpha() + vert, 255));
        }

        if (extended) {
            for (SettingElement settingElement : subSettingElements) {
                settingElement.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
            }
        }
    }

    public boolean isHoveredRed(double mouseX, double mouseY) {
        return mouseX > x + colorX &&
                mouseX < x + colorX + colorWidth &&
                mouseY > y + colorY &&
                mouseY < y + colorY + colorHeight;
    }
    public boolean isHoveredGreen(double mouseX, double mouseY) {
        return mouseX > x + colorX + 30 &&
                mouseX < x + colorX + 30 + colorWidth &&
                mouseY > y + colorY &&
                mouseY < y + colorY + colorHeight;
    }
    public boolean isHoveredBlue(double mouseX, double mouseY) {
        return mouseX > x + colorX + 60 &&
                mouseX < x + colorX + 60 + colorWidth &&
                mouseY > y + colorY &&
                mouseY < y + colorY + colorHeight;
    }
    public boolean isHoveredAlpha(double mouseX, double mouseY) {
        return mouseX >  x + colorX &&
                mouseX < x + colorX + colorWidth &&
                mouseY > y + colorY &&
                mouseY < y + colorY + colorHeight;
    }

    public String removeLastRed() {
        int stringLength = valueRedString.length();
        if (stringLength > 1) {
            valueRedString = valueRedString.substring(0, stringLength - 1);
        } else {
            valueRedString = "0";
        }

        return valueRedString;
    }
    public String addLastRed(String addition) {
        valueRedString += addition;
        return valueRedString;
    }

    public String removeLastGreen() {
        int stringLength = valueGreenString.length();
        if (stringLength > 1) {
            valueGreenString = valueGreenString.substring(0, stringLength - 1);
        } else {
            valueGreenString = "0";
        }

        return valueGreenString;
    }
    public String addLastGreen(String addition) {
        valueGreenString += addition;
        return valueGreenString;
    }

    public String removeLastBlue() {
        int stringLength = valueBlueString.length();
        if (stringLength > 1) {
            valueBlueString = valueBlueString.substring(0, stringLength - 1);
        } else {
            valueBlueString = "0";
        }

        return valueBlueString;
    }
    public String addLastBlue(String addition) {
        valueBlueString += addition;
        return valueBlueString;
    }

    public String removeLastAlpha() {
        int stringLength = valueAlphaString.length();
        if (stringLength > 1) {
            valueAlphaString = valueAlphaString.substring(0, stringLength - 1);
        } else {
            valueAlphaString = "0";
        }

        return valueAlphaString;
    }
    public String addLastAlpha(String addition) {
        valueAlphaString += addition;
        return valueAlphaString;
    }
}
