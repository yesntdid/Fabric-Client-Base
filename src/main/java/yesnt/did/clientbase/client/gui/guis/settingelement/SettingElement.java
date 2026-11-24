package yesnt.did.clientbase.client.gui.guis.settingelement;

import net.minecraft.client.gui.GuiGraphics;
import yesnt.did.clientbase.client.gui.guis.Element;
import yesnt.did.clientbase.client.gui.guis.settingelement.settingelements.*;
import yesnt.did.clientbase.client.system.items.module.modules.client.BaseClient;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.*;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class SettingElement extends Element {
    public Element supe;
    public Setting<?> setting;
    public List<SettingElement> subSettingElements;

    public final Color enabledColor = new Color(0, 170, 0, 255);
    public final Color enabledHoverColor = new Color(0, 255, 0, 255);
    public final Color disabledColor = new Color(0, 0, 0, 70);
    public final Color disabledHoverColor = new Color(45, 45, 45, 70);

    public SettingElement(Setting<?> setting, Element supe) {
        this.setting = setting;
        this.supe = supe;

        subSettingElements = new ArrayList<>();

        int subSubOffsetY = supe.height+1;
        AtomicInteger subOffsetX = new AtomicInteger();
        ModuleManager.INSTANCE.getModules().stream()
                .filter(m -> m instanceof BaseClient)
                .forEach(m -> subOffsetX.set(((BaseClient) m).offsetX.getValue()));
        for (Setting<?> subSetting : setting.getSubSettings()) {
            if (subSetting instanceof BooleanSetting booleanSetting) {
                BooleanElement booleanElement = new BooleanElement(booleanSetting, this);
                booleanElement.offsetY = subSubOffsetY;
                booleanElement.offsetX = subOffsetX.get();
                subSettingElements.add(booleanElement);
                subSubOffsetY += supe.height;
            } else if (subSetting instanceof NullSetting nullSetting) {
                NullElement nullElement = new NullElement(nullSetting, this);
                nullElement.offsetY = subSubOffsetY;
                nullElement.offsetX = subOffsetX.get();
                subSettingElements.add(nullElement);
                subSubOffsetY += supe.height;
            } else if (subSetting instanceof EnumSetting<?> enumSetting) {
                EnumElement enumElement = new EnumElement(enumSetting, this);
                enumElement.offsetY = subSubOffsetY;
                enumElement.offsetX = subOffsetX.get();
                subSettingElements.add(enumElement);
                subSubOffsetY += supe.height;
            } else if (subSetting instanceof ColorSetting colorSetting) {
                ColorElement colorElement = new ColorElement(colorSetting, this);
                colorElement.offsetY = subSubOffsetY;
                colorElement.offsetX = subOffsetX.get();
                subSettingElements.add(colorElement);
                subSubOffsetY += /*colorElement.colorsShown? supe.height * 4 :*/ supe.height;
            } else if (subSetting instanceof NumberSetting<?> numberSetting) {
                NumberElement numberElement = new NumberElement(numberSetting, this);
                numberElement.offsetY = subSubOffsetY;
                numberElement.offsetX = subOffsetX.get();
                subSettingElements.add(numberElement);
                subSubOffsetY += supe.height;
            } else if (subSetting instanceof StringSetting stringSetting) {
                StringElement stringElement = new StringElement(stringSetting, this);
                stringElement.offsetY = subSubOffsetY;
                stringElement.offsetX = subOffsetX.get();
                subSettingElements.add(stringElement);
                subSubOffsetY += supe.height;
            } else if (subSetting instanceof BindSetting bindSetting) {
                BindElement bindElement = new BindElement(bindSetting, this);
                bindElement.offsetY = subSubOffsetY;
                bindElement.offsetX = subOffsetX.get();
                subSettingElements.add(bindElement);
                subSubOffsetY += supe.height;
            }

            //subSubOffsetY += supe.height;
        }
    }

    public void updateDimensions() {
        this.x = supe.x + offsetX;
        this.y = supe.y + offsetY;
        this.width = supe.width;
        this.height = supe.height;
    }
    public void drawTextBox(GuiGraphics graphics, int x, int y, int width, int height, boolean listening, Color listeningColor, Color frameColor) {
        //? Background
        graphics.fill(
                this.x + x,
                this.y + y,
                this.x + x + width,
                this.y + y + height,
                Color.black.getRGB()
        );

        //? Top line
        graphics.hLine(
                this.x + x,
                this.x + x + width,
                this.y + y,
                listening ?
                        listeningColor.getRGB() :
                        frameColor.brighter().getRGB()
        );

        //? Bottom line
        graphics.hLine(
                this.x + x,
                this.x + x + width,
                this.y + y + height,
                listening ?
                        listeningColor.getRGB() :
                        frameColor.darker().getRGB()
        );

        //? Left line
        graphics.vLine(
                this.x + x,
                this.y + y,
                this.y + y + height,
                listening ?
                        listeningColor.getRGB() :
                        frameColor.brighter().getRGB()
        );

        //? Right line
        graphics.vLine(
                this.x + x + width,
                this.y + y,
                this.y + y + height,
                listening ?
                        listeningColor.getRGB() :
                        frameColor.darker().getRGB()
        );
    }
    /*public void drawOutline(GuiGraphics graphics, int x, int y, int width, int height, boolean listening, Color listeningColor) {
        Color none = new Color(0,0,0,0);

        //? Top line
        graphics.hLine(
                getSuperX() + x,
                getSuperX() + x + width,
                getSuperRelativeY() + y,
                listening ?
                        listeningColor.getRGB() :
                        none.getRGB()
        );

        //? Bottom line
        graphics.hLine(
                getSuperX() + x,
                getSuperX() + x + width,
                getSuperRelativeY() + y + height,
                listening ?
                        listeningColor.getRGB() :
                        none.getRGB()
        );

        //? Left line
        graphics.vLine(
                getSuperX() + x,
                getSuperRelativeY() + y,
                getSuperRelativeY() + y + height,
                listening ?
                        listeningColor.getRGB() :
                        none.getRGB()
        );

        //? Right line
        graphics.vLine(
                getSuperX() + x + width,
                getSuperRelativeY() + y,
                getSuperRelativeY() + y + height,
                listening ?
                        listeningColor.getRGB() :
                        none.getRGB()
        );
    }*/

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        updateDimensions();

        int textX = x + (width / 2);
        int textY = y + ((height / 2) - 3);

        graphics.fill(x, y, x + width, y + height, enabledColor.getRGB());
        graphics.drawCenteredString(mc.font, setting.getName(), textX, textY, Color.white.getRGB());

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.render(graphics, mouseX, mouseY, delta);
            }
        }
    }
    @Override
    public void mouseClicked(double mouseX, double mouseY, int button) {
        super.mouseClicked(mouseX, mouseY, button);

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        super.mouseDragged(mouseX, mouseY, button, dragX, dragY);

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.mouseDragged(mouseX, mouseY, button, dragX, dragY);
            }
        }
    }
    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        super.mouseReleased(mouseX, mouseY, button);

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.mouseReleased(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
            }
        }
    }
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        super.keyPressed(keyCode, scanCode, modifiers);

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }
    @Override
    public void keyReleased(int keyCode, int scanCode, int modifiers) {
        super.keyReleased(keyCode, scanCode, modifiers);

        if (extended) {
            for (SettingElement subSettingElement : subSettingElements) {
                subSettingElement.keyReleased(keyCode, scanCode, modifiers);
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
}
