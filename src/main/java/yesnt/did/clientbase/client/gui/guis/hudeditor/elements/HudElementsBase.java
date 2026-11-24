package yesnt.did.clientbase.client.gui.guis.hudeditor.elements;

import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.guis.Element;
import yesnt.did.clientbase.client.gui.guis.settingelement.SettingElement;
import yesnt.did.clientbase.client.gui.guis.settingelement.settingelements.*;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.module.modules.client.BaseClient;
import yesnt.did.clientbase.client.system.items.module.modules.client.HudEditor;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.*;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class HudElementsBase extends Element {
    public HudCategoryElement supe;
    public HudElement hudElement;
    public List<SettingElement> settingElements;
    public int dragX, dragY;

    private final Color enabledColor = new Color(0, 170, 0, 255);
    private final Color enabledHoverColor = new Color(0, 255, 0, 255);
    private final Color disabledColor = new Color(0, 0, 0, 70);
    private final Color disabledHoverColor = new Color(45, 45, 45, 70);

    public HudElementsBase(HudElement hudElement, HudCategoryElement supe) {
        this.supe = supe;
        this.hudElement = hudElement;

        settingElements = new ArrayList<>();

        int subOffsetY = supe.height+1;
        AtomicInteger subOffsetX = new AtomicInteger();
        ModuleManager.INSTANCE.getModules().stream()
                .filter(m -> m instanceof BaseClient)
                .forEach(m -> subOffsetX.set(((BaseClient) m).offsetX.getValue()));
        for (Setting<?> setting : hudElement.getSettings()) {
            if (setting instanceof BooleanSetting booleanSetting) {
                BooleanElement booleanElement = new BooleanElement(booleanSetting, this);
                booleanElement.offsetY = subOffsetY;
                booleanElement.offsetX = subOffsetX.get();
                settingElements.add(booleanElement);
                subOffsetY += supe.height;
            } else if (setting instanceof NullSetting nullSetting) {
                NullElement nullElement = new NullElement(nullSetting, this);
                nullElement.offsetY = subOffsetY;
                nullElement.offsetX = subOffsetX.get();
                settingElements.add(nullElement);
                subOffsetY += supe.height;
            } else if (setting instanceof EnumSetting<?> enumSetting) {
                EnumElement enumElement = new EnumElement(enumSetting, this);
                enumElement.offsetY = subOffsetY;
                enumElement.offsetX = subOffsetX.get();
                settingElements.add(enumElement);
                subOffsetY += supe.height;
            } else if (setting instanceof ColorSetting colorSetting) {
                ColorElement colorElement = new ColorElement(colorSetting, this);
                colorElement.offsetY = subOffsetY;
                colorElement.offsetX = subOffsetX.get();
                settingElements.add(colorElement);
                subOffsetY += supe.height;
            } else if (setting instanceof NumberSetting<?> numberSetting) {
                NumberElement numberElement = new NumberElement(numberSetting, this);
                numberElement.offsetY = subOffsetY;
                numberElement.offsetX = subOffsetX.get();
                settingElements.add(numberElement);
                subOffsetY += supe.height;
            } else if (setting instanceof StringSetting stringSetting) {
                StringElement stringElement = new StringElement(stringSetting, this);
                stringElement.offsetY = subOffsetY;
                stringElement.offsetX = subOffsetX.get();
                settingElements.add(stringElement);
                subOffsetY += supe.height;
            } else if (setting instanceof BindSetting bindSetting) {
                BindElement bindElement = new BindElement(bindSetting, this);
                bindElement.offsetY = subOffsetY;
                bindElement.offsetX = subOffsetX.get();
                settingElements.add(bindElement);
                subOffsetY += supe.height;
            }

            //subOffsetY += supe.height;
        }
    }

    public void updateDimensions() {
        this.x = supe.x + offsetX;
        this.y = supe.y + offsetY;
        this.width = supe.width;
        this.height = supe.height;
    }
    public Color fillColor(double mouseX, double mouseY) {
        Color fillColor;
        boolean hovered = isHovered(mouseX, mouseY);
        boolean enabled = hudElement.enabled();

        if (enabled) {
            if (hovered) {
                fillColor = enabledHoverColor;
            } else {
                fillColor = enabledColor;
            }
        } else {
            if (hovered) {
                fillColor = disabledHoverColor;
            } else {
                fillColor = disabledColor;
            }
        }

        return fillColor;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        String name = String.format("%s %s", hudElement.getName(), extended? "-" : "+");
        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);
        int fillColor = fillColor(mouseX, mouseY).getRGB();
        int fillColorDark = fillColor(mouseX, mouseY).darker().getRGB();

        Color fillColor2 = new Color(184, 184, 184, 100);
        Color lineColor = new Color(193, 193, 193, 200);
        if (mc.screen instanceof HudScreen && hudElement.enabled()) {
            graphics.fill(hudElement.x, hudElement.y, hudElement.x + hudElement.width, hudElement.y + hudElement.height, fillColor2.getRGB());
        }

        if (hudElement.hiddenGui) {
            Color color = fillColor(mouseX,mouseY).darker();
            Color alpha = new Color(color.getRed(), color.getGreen(), color.getBlue(), 30);

            graphics.fill(x, y, x + width, y + height, alpha.getRGB());

            Color textAlpha = new Color(255, 255, 255,50);
            graphics.drawCenteredString(globalFont, name, textX, textY, textAlpha.getRGB());

        } else {
            graphics.fill(x, y, x + width, y + height, fillColor);
            graphics.drawCenteredString(globalFont, name, textX, textY, Color.white.getRGB());
        }

        if (supe.inEditorMode) {//ToDo: make graphic textures work using blit
            if (hudElement.hiddenGui) {
                drawEye(graphics, x + 2, y + 5, Color.darkGray.getRGB(), false);
            } else {
                drawEye(graphics, x + 2, y + 5, Color.lightGray.getRGB(), true);
            }
        }

        graphics.hLine(x,x+width-1,y,fillColorDark);
        graphics.hLine(x,x+width-1,y+height-1,fillColorDark);
        //graphics.drawCenteredString(globalFont, name, textX, textY, Color.white.getRGB());

        if (extended) {
            for (SettingElement settingElement : settingElements) {
                settingElement.render(graphics, mouseX, mouseY, delta);
            }
        }
    }

    public void drawEye(GuiGraphics graphics, int x, int y, int color, boolean on) {
        if (on) {
            graphics.hLine(x + 2,   x + 9,  y + 0,  color);
            graphics.hLine(x + 1,   x + 2,  y + 1,  color);
            graphics.hLine(x + 9,   x + 10, y + 1,  color);
            graphics.hLine(x + 0,   x + 1,  y + 2,  color);
            graphics.hLine(x + 3,   x + 5,  y + 2,  color);
            graphics.hLine(x + 10,  x + 11, y + 2,  color);
            graphics.hLine(x + 0,   x + 0,  y + 3,  color);
            graphics.hLine(x + 2,   x + 6,  y + 3,  color);
            graphics.hLine(x + 11,  x + 11, y + 3,  color);
            graphics.hLine(x + 0,   x + 1,  y + 4,  color);
            graphics.hLine(x + 3,   x + 5,  y + 4,  color);
            graphics.hLine(x + 10,  x + 11, y + 4,  color);
            graphics.hLine(x + 1,   x + 2,  y + 5,  color);
            graphics.hLine(x + 9,   x + 10, y + 5,  color);
            graphics.hLine(x + 2,   x + 9,  y + 6,  color);
        } else {
            graphics.hLine(x + 2,   x + 9,  y + 0,  color);
            graphics.hLine(x + 1,   x + 2,  y + 1,  color);
            graphics.hLine(x + 9,   x + 10, y + 1,  color);
            graphics.hLine(x + 0,   x + 1,  y + 2,  color);
            graphics.hLine(x + 6,   x + 8,  y + 2,  color);
            graphics.hLine(x + 10,  x + 11, y + 2,  color);
            graphics.hLine(x + 0,   x + 0,  y + 3,  color);
            graphics.hLine(x + 5,   x + 9,  y + 3,  color);
            graphics.hLine(x + 11,  x + 11, y + 3,  color);
            graphics.hLine(x + 0,   x + 1,  y + 4,  color);
            graphics.hLine(x + 6,   x + 8,  y + 4,  color);
            graphics.hLine(x + 10,  x + 11, y + 4,  color);
            graphics.hLine(x + 1,   x + 2,  y + 5,  color);
            graphics.hLine(x + 9,   x + 10, y + 5,  color);
            graphics.hLine(x + 2,   x + 9,  y + 6,  color);
        }
    }

    public void startDragging(double mouseX, double mouseY) {
        hudElement.dragging = true;
        dragX = (int) (mouseX - hudElement.x);
        dragY = (int) (mouseY - hudElement.y);
    }
    public void updatePose(double mouseX, double mouseY) {
        if (!hudElement.dragging) return;

        hudElement.x = (int) (mouseX - dragX);
        hudElement.y = (int) (mouseY - dragY);

        checkPos();
    }
    public void checkPos() {
        if (!hudElement.dragging) return;

        int lockDistance = HudEditor.lockDist.getValue();
        int scaledWidth = mc.getWindow().getGuiScaledWidth() - 1;
        int scaledHeight = mc.getWindow().getGuiScaledHeight() - 1;
        int widthLock = scaledWidth - lockDistance;
        int heightLock = scaledHeight - lockDistance;

        // Keeps it in window border
        if (hudElement.x <= 0) hudElement.x = 0;
        if (hudElement.y <= 0) hudElement.y = 0;
        if (hudElement.x + hudElement.width  >= scaledWidth)  hudElement.x = scaledWidth -  hudElement.width;
        if (hudElement.y + hudElement.height >= scaledHeight) hudElement.y = scaledHeight - hudElement.height;

        updateCheck();
    }
    public void updateCheck() {
        int lockDistance = HudEditor.lockDist.getValue();
        int scaledWidth = mc.getWindow().getGuiScaledWidth() - 1;
        int scaledHeight = mc.getWindow().getGuiScaledHeight() - 1;
        int widthLock = scaledWidth - lockDistance;
        int heightLock = scaledHeight - lockDistance;

        checkElementPose(lockDistance, scaledWidth, scaledHeight, widthLock, heightLock);

        switch (hudElement.lockType.getValue()) {
            case HudElement.lockTypes.topLeft -> {
                hudElement.x = 0;
                hudElement.y = 0;
            }
            case HudElement.lockTypes.topMiddle -> {
                hudElement.y = 0;
            }
            case HudElement.lockTypes.topRight -> {
                hudElement.x = scaledWidth - hudElement.width;
                hudElement.y = 0;
            }
            case HudElement.lockTypes.bottomLeft -> {
                hudElement.x = 0;
                hudElement.y = scaledHeight - hudElement.height;
            }
            case HudElement.lockTypes.bottomMiddle -> {
                hudElement.y = scaledHeight - hudElement.height;
            }
            case HudElement.lockTypes.bottomRight -> {
                hudElement.x = scaledWidth - hudElement.width;
                hudElement.y = scaledHeight - hudElement.height;
            }
            case middleLeft ->  {
                hudElement.x = 0;
            }
            case middleRight -> {
                hudElement.x = scaledWidth - hudElement.width;
            }
        }
    }
    //Todo: Maybe make it lock based on mouse pose?
    public void checkElementPose(int lockDistance, int scaledWidth, int scaledHeight, int widthLock, int heightLock) {
        boolean inTopLeft      = hudElement.x <= lockDistance && hudElement.y <= lockDistance;
        boolean inTopMiddle    = hudElement.x >= lockDistance && hudElement.x + hudElement.width <= widthLock && hudElement.y <= lockDistance;
        boolean inTopRight     = hudElement.x + hudElement.width >= widthLock && hudElement.y <= lockDistance;

        boolean inBottomLeft   = hudElement.x <= lockDistance && hudElement.y + hudElement.height >= heightLock;
        boolean inBottomMiddle = hudElement.x >= lockDistance && hudElement.x + hudElement.width <= widthLock && hudElement.y + hudElement.height >= heightLock;
        boolean inBottomRight  = hudElement.x + hudElement.width >= widthLock && hudElement.y + hudElement.height >= heightLock;

        boolean inMidLeft      = hudElement.x <= lockDistance && hudElement.y >= lockDistance && hudElement.y <= heightLock;
        boolean inMidRight     = hudElement.x + hudElement.width >= widthLock && hudElement.y >= lockDistance && hudElement.y <= heightLock;

        if (inTopLeft) {
            hudElement.lockType.setValue(HudElement.lockTypes.topLeft);
        } else if (inTopRight) {
            hudElement.lockType.setValue(HudElement.lockTypes.topRight);
        } else if (inTopMiddle) {
            hudElement.lockType.setValue(HudElement.lockTypes.topMiddle);
        } else if (inBottomLeft) {
            hudElement.lockType.setValue(HudElement.lockTypes.bottomLeft);
        } else if (inBottomRight) {
            hudElement.lockType.setValue(HudElement.lockTypes.bottomRight);
        } else if (inBottomMiddle) {
            hudElement.lockType.setValue(HudElement.lockTypes.bottomMiddle);
        } else if (inMidLeft) {
            hudElement.lockType.setValue(HudElement.lockTypes.middleLeft);
        } else if (inMidRight) {
            hudElement.lockType.setValue(HudElement.lockTypes.middleRight);
        } else {
            hudElement.lockType.setValue(HudElement.lockTypes.none);
        }
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button) {
        if (isHovered(mouseX, mouseY) && !supe.inEditorMode) {
            playClickSound();

            if (button == GLFW.GLFW_MOUSE_BUTTON_1) {
                hudElement.toggle();
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_2) {
                toggleExtend();

                for (HudCategoryElement hudCategoryElement : HudScreen.INSTANCE.hudCategoryElements) {
                    hudCategoryElement.updateOffsetY();
                }
            }
        } else if (isHoveredEye(mouseX, mouseY) && supe.inEditorMode) {
            playClickSound();

            if (button == GLFW.GLFW_MOUSE_BUTTON_1) {
                hudElement.hiddenGui = !hudElement.hiddenGui;
                if (hudElement.hiddenGui && !BaseClient.keepEnabled.getValue()) {
                    hudElement.setEnabled(false);
                }
            }
        } else if (isHoveredElement(mouseX, mouseY) && !hudElement.hiddenGui) {
            startDragging(mouseX, mouseY);
        }

        if (extended) {
            for (SettingElement settingElement : settingElements) {
                settingElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (hudElement.enabled() && !hudElement.hiddenGui && hudElement.dragging) {
            updatePose(mouseX, mouseY);
        }
        if (extended) {
            for (SettingElement settingElement : settingElements) {
                settingElement.mouseDragged(mouseX, mouseY, button, dragX, dragY);
            }
        }
    }
    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        hudElement.dragging = false;
        if (extended) {
            for (SettingElement settingElement : settingElements) {
                settingElement.mouseReleased(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (isHovered(mouseX, mouseY)) {
            if (extended) {
                for (SettingElement settingElement : settingElements) {
                    settingElement.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
                }
            }
        }
    }
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        if (extended) {
            for (SettingElement settingElement : settingElements) {
                settingElement.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }
    @Override
    public void keyReleased(int keyCode, int scanCode, int modifiers) {
        if (extended) {
            for (SettingElement settingElement : settingElements) {
                settingElement.keyReleased(keyCode, scanCode, modifiers);
            }
        }
    }
    @Override
    public boolean isHovered(double mouseX, double mouseY) {
        return  mouseX > x &&
                mouseX < x + width &&
                mouseY > y &&
                mouseY < y + height;
    }
    public boolean isHoveredEye(double mouseX, double mouseY) {
        return  mouseX > x + 2 &&
                mouseX < x + 25 &&
                mouseY > y + 2 &&
                mouseY < y + 15;
    }
    public boolean isHoveredElement(double mouseX, double mouseY) {
        return  mouseX > hudElement.x &&
                mouseX < hudElement.x + hudElement.width &&
                mouseY > hudElement.y &&
                mouseY < hudElement.y + hudElement.height;
    }
}
