package yesnt.did.clientbase.client.system.items.hudelement;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.core.util.utils.EnumUtils;

import java.awt.*;
import java.util.List;

public class ListHudElement extends HudElement {
    private List<?> list;
    private int listHeight = 0;
    private Color textColor = new Color(255, 255, 255, 255);

    public enum alignmentModes {
        upLeft,
        upRight,
        downLeft,
        downRight
    }
    public EnumUtils<alignmentModes> alignmentMode = new EnumUtils<>(alignmentModes.upLeft);

    public ListHudElement(@NotNull String name, String description, @NotNull HudCategory category) {
        super(name, description, category);

        setWidth(9);
        setHeight(9);
    }

    @Override
    public void onRender(GuiGraphics graphics, DeltaTracker deltaTracker) {
        graphics.pose().pushPose();
        graphics.pose().translate(0, 0, 1000);
        if (alignmentMode.getValue() == alignmentModes.upLeft) {
            for (Object object : list) {
                graphics.drawString(mc.font, object.toString(), x, y + listHeight, textColor.getRGB());
                listHeight += 9;
            }
        } else if (alignmentMode.getValue() == alignmentModes.upRight) {
            for (Object object : list) {
                int xChange = x + width;
                int subtract = xChange - mc.font.width(object.toString());
                graphics.drawString(mc.font, object.toString(), subtract, y + listHeight, textColor.getRGB());
                listHeight += 9;
            }
        } else if (alignmentMode.getValue() == alignmentModes.downLeft) {
            for (Object object : list) {
                graphics.drawString(mc.font, object.toString(), x, y + height - listHeight - 9, textColor.getRGB());
                listHeight += 9;
            }
        } else if (alignmentMode.getValue() == alignmentModes.downRight) {
            for (Object object : list) {
                int xChange = x + width;
                int subtract = xChange - mc.font.width(object.toString());
                graphics.drawString(mc.font, object.toString(), subtract, y + height - listHeight - 9, textColor.getRGB());
                listHeight += 9;
            }
        }

        listHeight = 0;
        graphics.pose().popPose();
    }

    public void setList(List<?> list) {
        this.list = list;

        setDimensions();
        setAlignment();
    }

    public void setAlignment() {
        int scaledWidth = mc.getWindow().getGuiScaledWidth() - 1;
        int scaledHeight = mc.getWindow().getGuiScaledHeight() - 1;

        int middleScreenX = scaledWidth / 2;
        int middleScreenY = scaledHeight / 2;

        int middleX = x + (width / 2);
        int middleY =  y + (height / 2);

        if (middleX < middleScreenX && middleY < middleScreenY) {
            alignmentMode.setValue(alignmentModes.upLeft);
        } else if (middleX >= middleScreenX && middleY < middleScreenY) {
            alignmentMode.setValue(alignmentModes.upRight);
        } else if (middleX < middleScreenX && middleY >= middleScreenY) {
            alignmentMode.setValue(alignmentModes.downLeft);
        } else if (middleX >= middleScreenX && middleY >= middleScreenY) {
            alignmentMode.setValue(alignmentModes.downRight);
        }
    }
    public void setDimensions() {
        int getHeight = 0;
        if (list.isEmpty()) return;
        Object longestObject = list.getFirst();

        for (Object object : list) {
            if (object.toString().length() > longestObject.toString().length()) longestObject = object;
            getHeight++;
        }
        int stringWidth = mc.font.width(longestObject.toString());

        setHeight(getHeight*9);
        setWidth(stringWidth);
    }
    public List<?> getList() {
        return list;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
    }
}
