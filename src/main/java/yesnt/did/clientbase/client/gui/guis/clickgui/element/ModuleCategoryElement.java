package yesnt.did.clientbase.client.gui.guis.clickgui.element;

import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.gui.guis.Element;
import yesnt.did.clientbase.client.gui.guis.settingelement.SettingElement;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.Module.ModuleCategory;
import yesnt.did.clientbase.client.system.manager.ModuleManager;
import yesnt.did.clientbase.core.util.utils.ListUtils;

import java.awt.*;
import java.util.*;
import java.util.List;

public class ModuleCategoryElement extends Element {
    public ModuleCategory moduleCategory;
    public List<ModuleElement> moduleElements;

    public int dragX,dragY,poseZ;
    List<SettingElement> subSettingElements = new ArrayList<>();
    List<Integer> moduleElementOffset = new ArrayList<>();
    Map<SettingElement, Integer> elementIndexMap = new HashMap<>();
    public boolean dragging, inEditorMode;

    public int baseColor = new Color(0,0,0,255).getRGB();
    public int clickedColor = new Color(0, 169, 0,255).getRGB();

    public ModuleCategoryElement(ModuleCategory category, int x, int y, int width, int height, int poseZ) {
        this.moduleCategory = category;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.poseZ = poseZ;
        this.dragging = false;

        moduleElements = new ArrayList<>();

        int offsetY = height+1;
        int offsetX = 0;

        for (Module module : ModuleManager.INSTANCE.getModulesInCategory(category)) {
            ModuleElement moduleElement = new ModuleElement(module, this);
            moduleElement.offsetY = offsetY;
            moduleElement.offsetX = offsetX;
            moduleElements.add(moduleElement);
            offsetY += height+1;
        }
    }

    public void startDragging(double mouseX, double mouseY) {
        dragging = true;
        dragX = (int) (mouseX - x);
        dragY = (int) (mouseY - y);
    }
    public void updatePose(double mouseX, double mouseY) {
        if (!dragging) return;

        x = (int) (mouseX - dragX);
        y = (int) (mouseY - dragY);

        checkPos();
    }
    public void checkPos() {
        if (!dragging) return;

        int scaledWidth = mc.getWindow().getGuiScaledWidth();
        int scaledHeight = mc.getWindow().getGuiScaledHeight();

        if (x <= 0) x = 0;
        if (y <= 0) y = 0;
        if (x + width >= scaledWidth) x = scaledWidth - width;
        if (y + height >= scaledHeight) y = scaledHeight - height;
    }
    public ModuleCategoryElement highestHoveredCategory(double mouseX, double mouseY) {
        List<ModuleCategoryElement> hoveredCategories = new ArrayList<>();
        ModuleCategoryElement highestCategory = null;
        int highestLayer = 0;

        for (ModuleCategoryElement category : BaseGUI.INSTANCE.moduleCategoryElements) {
            if (category.isHovered(mouseX, mouseY)) hoveredCategories.add(category);
        }

        for (ModuleCategoryElement category : hoveredCategories) {
            if (category.poseZ > highestLayer) {
                highestLayer = category.poseZ;
                highestCategory = category;
            }
        }

        return highestCategory;
    }
    public void updateLayer(double mouseX, double mouseY) {
        ModuleCategoryElement highestCE = highestHoveredCategory(mouseX, mouseY);

        for (ModuleCategoryElement moduleCategoryElement : BaseGUI.INSTANCE.moduleCategoryElements) {
            if (moduleCategoryElement == highestCE) continue;

            if (moduleCategoryElement.poseZ > highestCE.poseZ) moduleCategoryElement.poseZ--;
            moduleCategoryElement.dragging = false;
        }

        highestCE.poseZ = 9;
    }
    public void updateOffsetY() {
        updateModule();
    }
    public void updateModule() {
        moduleElementOffset.add(0, 0);

        moduleElementOffset.add(1, 0);
        for (ModuleElement moduleElement : moduleElements) {
            if (moduleElement.module.hiddenGui && !inEditorMode) continue;
            moduleElementOffset.set(1, moduleElementOffset.get(1) + height);
            moduleElement.offsetY = moduleElementOffset.get(1);

            moduleElementOffset.set(0, moduleElementOffset.get(0) + 1);
            updateSetting(moduleElement);
        }
    }
    public void updateSetting(ModuleElement moduleElement) {
        if (moduleElement.extended) {
            moduleElementOffset.add(2, 0);
            for (SettingElement settingElement : moduleElement.settingElements) {
                if (settingElement.setting.hiddenGui && !inEditorMode) continue;
                moduleElementOffset.set(1, moduleElementOffset.get(1) + height);
                moduleElementOffset.set(2, moduleElementOffset.get(2) + height);
                settingElement.offsetY = moduleElementOffset.get(2);

                moduleElementOffset.set(0, moduleElementOffset.get(0) + 1);
                updateSubSetting(settingElement);
            }
        }
    }
    public void updateSubSetting(SettingElement settingElement) {
        if (settingElement.extended) {
            moduleElementOffset.add(3, 0);
            for (SettingElement subSettingElement : settingElement.subSettingElements) {
                if (subSettingElement.setting.hiddenGui && !inEditorMode) continue;
                moduleElementOffset.set(1, moduleElementOffset.get(1) + height);
                moduleElementOffset.set(2, moduleElementOffset.get(2) + height);
                moduleElementOffset.set(3, moduleElementOffset.get(3) + height);
                subSettingElement.offsetY = moduleElementOffset.get(3);

                moduleElementOffset.set(0, moduleElementOffset.get(0) + 1);
                updateSubSubSetting(subSettingElement);
            }
        }
    }
    public void updateSubSubSetting(SettingElement settingElement) {
        if (settingElement.extended) {
            moduleElementOffset.add(4, 0);
            //ToDo: give Elements a hidden boolean for gui and arrayList
            for (SettingElement subSettingElement : settingElement.subSettingElements) {
                if (subSettingElement.setting.hiddenGui && !inEditorMode) continue;
                moduleElementOffset.set(1, moduleElementOffset.get(1) + height);
                moduleElementOffset.set(2, moduleElementOffset.get(2) + height);
                moduleElementOffset.set(3, moduleElementOffset.get(3) + height);
                moduleElementOffset.set(4, moduleElementOffset.get(4) + height);
                subSettingElement.offsetY = moduleElementOffset.get(4);

                moduleElementOffset.set(0, moduleElementOffset.get(0) + 1);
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
        renderGui(graphics, mouseX, mouseY, delta);
    }
    public void renderGui(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        int textX = x + (width / 2);
        int textY = y + (height / 2) - 3;
        String title = String.format("%s:%s %s", moduleCategory.categoryName, poseZ, extended? "-" : "+");

        graphics.pose().pushPose();
        graphics.pose().translate(0,0,poseZ);

        graphics.fill(x, y, x + width, y + height, dragging? clickedColor : baseColor);
        graphics.renderOutline(x, y, width, height, Color.lightGray.getRGB());
        graphics.drawCenteredString(globalFont, title, textX, textY, Color.white.getRGB());

        if (extended) {
            for (ModuleElement moduleElement : moduleElements) {
                if (!moduleElement.module.hiddenGui || inEditorMode) moduleElement.render(graphics, mouseX, mouseY, delta);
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
            for (ModuleElement moduleElement : moduleElements) {
                if (!moduleElement.module.hiddenGui || inEditorMode) moduleElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        updatePose(mouseX, mouseY);

        if (extended) {
            for (ModuleElement moduleElement : moduleElements) {
                if (!moduleElement.module.hiddenGui || inEditorMode) moduleElement.mouseDragged(mouseX, mouseY, button, dragX, dragY);
            }
        }
    }
    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        if (button == GLFW.GLFW_MOUSE_BUTTON_1 && dragging) {
            dragging = false;
        }

        if (extended) {
            for (ModuleElement moduleElement : moduleElements) {
                moduleElement.mouseReleased(mouseX, mouseY, button);
            }
        }
    }
    @Override
    public void mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (extended) {
            for (ModuleElement moduleElement : moduleElements) {
                if (!moduleElement.module.hiddenGui || inEditorMode) moduleElement.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
            }
        }
    }
    @Override
    public void keyPressed(int keyCode, int scanCode, int modifiers) {
        if (extended) {
            for (ModuleElement moduleElement : moduleElements) {
                if (!moduleElement.module.hiddenGui || inEditorMode) moduleElement.keyPressed(keyCode, scanCode, modifiers);
            }
        }
    }
    @Override
    public void keyReleased(int keyCode, int scanCode, int modifiers) {
        if (extended) {
            for (ModuleElement moduleElement : moduleElements) {
                if (!moduleElement.module.hiddenGui || inEditorMode) moduleElement.keyReleased(keyCode, scanCode, modifiers);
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
