package yesnt.did.clientbase.client.gui.guis.hudeditor.elements;

import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.guis.Element;
import yesnt.did.clientbase.client.gui.guis.settingelement.SettingElement;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement.HudCategory;
import yesnt.did.clientbase.client.system.manager.HudElementManager;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HudCategoryElement extends Element {
    public HudCategory hudCategory;
    public List<HudElementsBase> hudHudElementsBases;

    public int dragX,dragY,poseZ;
    List<SettingElement> subSettingElements = new ArrayList<>();
    List<Integer> hudElementOffset = new ArrayList<>();
    Map<SettingElement, Integer> elementIndexMap = new HashMap<>();
    public boolean dragging, inEditorMode;

    public int baseColor = new Color(0,0,0,255).getRGB();
    public int clickedColor = new Color(0, 169, 0,255).getRGB();

    public HudCategoryElement(HudCategory category, int x, int y, int width, int height, int poseZ) {
        this.hudCategory = category;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.poseZ = poseZ;
        this.dragging = false;

        hudHudElementsBases = new ArrayList<>();

        int offsetY = height+1;
        int offsetX = 0;
        for (HudElement hudElement : HudElementManager.INSTANCE.getHudElementsInCategory(category)) {
            HudElementsBase hudElementBase = new HudElementsBase(hudElement, this);
            hudElementBase.offsetY = offsetY;
            hudElementBase.offsetX = offsetX;
            hudHudElementsBases.add(hudElementBase);
            offsetY += height+1;
        }
    }

    public void startDragging(double mouseX, double mouseY) {
        dragging = true;
        this.dragX = (int) (mouseX - this.x);
        this.dragY = (int) (mouseY - this.y);
    }
    public void updatePose(double mouseX, double mouseY) {
        if (!dragging) return;

        this.x = (int) (mouseX - this.dragX);
        this.y = (int) (mouseY - this.dragY);

        checkPos();
    }
    public void checkPos() {
        int scaledWidth = mc.getWindow().getGuiScaledWidth();
        int scaledHeight = mc.getWindow().getGuiScaledHeight();

        if (this.x <= 0) this.x = 0;
        if (this.y <= 0) this.y = 0;
        if (this.x + this.width >= scaledWidth) this.x = scaledWidth - this.width;
        if (this.y + this.height >= scaledHeight) this.y = scaledHeight - this.height;
    }
    public HudCategoryElement highestHoveredCategory(double mouseX, double mouseY) {
        List<HudCategoryElement> hoveredCategories = new ArrayList<>();
        HudCategoryElement highestCategory = null;
        int highestLayer = 0;

        for (HudCategoryElement category : HudScreen.INSTANCE.hudCategoryElements) {
            if (category.isHovered(mouseX, mouseY)) hoveredCategories.add(category);
        }

        for (HudCategoryElement category : hoveredCategories) {
            if (category.poseZ > highestLayer) {
                highestLayer = category.poseZ;
                highestCategory = category;
            }
        }

        return highestCategory;
    }
    public void updateLayer(double mouseX, double mouseY) {
        HudCategoryElement highestCE = highestHoveredCategory(mouseX, mouseY);

        for (HudCategoryElement hudCategoryElement : HudScreen.INSTANCE.hudCategoryElements) {
            if (hudCategoryElement == highestCE) continue;

            if (hudCategoryElement.poseZ > highestCE.poseZ) hudCategoryElement.poseZ--;
            hudCategoryElement.dragging = false;
        }

        highestCE.poseZ = 3;
    }
    public void updateOffsetY() {
        updateHudElement();
    }
    public void updateHudElement() {
        hudElementOffset.add(0, 0);

        hudElementOffset.add(1, 0);
        for (HudElementsBase hudElementsBase : hudHudElementsBases) {
            if (hudElementsBase.hudElement.hiddenGui && !inEditorMode) continue;
            hudElementOffset.set(1, hudElementOffset.get(1) + height);
            hudElementsBase.offsetY = hudElementOffset.get(1);

            hudElementOffset.set(0, hudElementOffset.get(0) + 1);
            updateSetting(hudElementsBase);
        }
    }
    public void updateSetting(HudElementsBase hudElementsBase) {
        if (hudElementsBase.extended) {
            hudElementOffset.add(2, 0);
            for (SettingElement settingElement : hudElementsBase.settingElements) {
                if (settingElement.setting.hiddenGui && !inEditorMode) continue;
                hudElementOffset.set(1, hudElementOffset.get(1) + height);
                hudElementOffset.set(2, hudElementOffset.get(2) + height);
                settingElement.offsetY = hudElementOffset.get(2);

                hudElementOffset.set(0, hudElementOffset.get(0) + 1);
                updateSubSetting(settingElement);
            }
        }
    }
    public void updateSubSetting(SettingElement settingElement) {
        if (settingElement.extended) {
            hudElementOffset.add(3, 0);
            for (SettingElement subSettingElement : settingElement.subSettingElements) {
                if (subSettingElement.setting.hiddenGui && !inEditorMode) continue;
                hudElementOffset.set(1, hudElementOffset.get(1) + height);
                hudElementOffset.set(2, hudElementOffset.get(2) + height);
                hudElementOffset.set(3, hudElementOffset.get(3) + height);
                subSettingElement.offsetY = hudElementOffset.get(3);

                hudElementOffset.set(0, hudElementOffset.get(0) + 1);
                updateSubSubSetting(subSettingElement);
            }
        }
    }
    public void updateSubSubSetting(SettingElement settingElement) {
        if (settingElement.extended) {
            hudElementOffset.add(4, 0);
            //ToDo: give Elements a hidden boolean for gui and arrayList
            for (SettingElement subSettingElement : settingElement.subSettingElements) {
                if (subSettingElement.setting.hiddenGui && !inEditorMode) continue;
                hudElementOffset.set(1, hudElementOffset.get(1) + height);
                hudElementOffset.set(2, hudElementOffset.get(2) + height);
                hudElementOffset.set(3, hudElementOffset.get(3) + height);
                hudElementOffset.set(4, hudElementOffset.get(4) + height);
                subSettingElement.offsetY = hudElementOffset.get(4);

                hudElementOffset.set(0, hudElementOffset.get(0) + 1);
                //updateSubSetting(settingElement);
            }
        }
    }

    //ToDo: Make work
    /*public void updateSubSetting(SettingElement settingElement) {
        if (settingElement.extended) {
            int index = settingElement.subSettingElements.size() + elementOffset.getFirst();
            List<SettingElement> settingElements = settingElement.subSettingElements;

            for (int i = elementOffset.getFirst(); i < index; i++) {
                elementOffset.add(i, 0);

                elementIndexMap.put(settingElements.get(i - elementOffset.getFirst()), i);
                System.out.println(i - elementOffset.getFirst());
            }

            for (SettingElement subSettingElement : settingElement.subSettingElements) {
                elementOffset.set(1, elementOffset.get(1) + height);
                elementOffset.set(2, elementOffset.get(2) + height);

                elementOffset.set(
                        elementIndexMap.get(subSettingElement),
                        elementOffset.get(elementIndexMap.get(subSettingElement)) + height
                );
                subSettingElement.offsetY = elementOffset.get(elementIndexMap.get(subSettingElement));

                elementOffset.set(0, elementOffset.getFirst() + 1);
            }
        }
    }*/

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {

    }

    public void renderHud(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        int textX = x + (width / 2);
        int textY = y + (height / 2) - 3;
        String title = String.format("%s:%s %s", hudCategory.categoryName, poseZ, extended? "-" : "+");

        graphics.pose().pushPose();
        graphics.pose().translate(0,0,poseZ);

        graphics.fill(x, y, x + width, y + height, dragging? clickedColor : baseColor);
        graphics.renderOutline(x, y, width, height, Color.lightGray.getRGB());
        graphics.drawCenteredString(globalFont, title, textX, textY, Color.white.getRGB());

        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                if (!hudElementsBase.hudElement.hiddenGui || inEditorMode) hudElementsBase.render(graphics, mouseX, mouseY, delta);
            }
        }

        graphics.pose().popPose();
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button) {
        if (isHovered(mouseX, mouseY)) {
            if (this != highestHoveredCategory(mouseX, mouseY)) return;
            updateLayer(mouseX, mouseY);

            playClickSound();

            updateOffsetY();


            if (button == GLFW.GLFW_MOUSE_BUTTON_1) {
                startDragging(mouseX, mouseY);
            }
            if (button == GLFW.GLFW_MOUSE_BUTTON_2) {
                toggleExtend();
            }
        }

        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                if (!hudElementsBase.hudElement.hiddenGui || inEditorMode) hudElementsBase.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        updatePose(mouseX, mouseY);

        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                if (!hudElementsBase.hudElement.hiddenGui || inEditorMode) hudElementsBase.mouseDragged(mouseX, mouseY, button,  dragX, dragY);
            }
        }
    }
    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        if (button == GLFW.GLFW_MOUSE_BUTTON_1 && dragging) {
            dragging = false;
        }

        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                hudElementsBase.mouseReleased(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                if (!hudElementsBase.hudElement.hiddenGui || inEditorMode) hudElementsBase.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
            }
        }
    }
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                if (!hudElementsBase.hudElement.hiddenGui || inEditorMode) hudElementsBase.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }
    @Override
    public void keyReleased(int keyCode, int scanCode, int modifiers) {
        if (extended) {
            for (HudElementsBase hudElementsBase : hudHudElementsBases) {
                if (!hudElementsBase.hudElement.hiddenGui || inEditorMode) hudElementsBase.keyReleased(keyCode, scanCode, modifiers);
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
