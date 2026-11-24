package yesnt.did.clientbase.client.system.items.hudelement;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import org.jetbrains.annotations.NotNull;

import java.awt.*;

public class TextHudElement extends HudElement {
    private String text = "";
    private Color textColor = new Color(255, 255, 255, 255);

    public TextHudElement(@NotNull String name, String description, @NotNull HudCategory category) {
        super(name, description, category);

        setHeight(9);
        setText(text);
    }

    @Override
    public void onRender(GuiGraphics graphics, DeltaTracker deltaTracker) {
        graphics.drawString(mc.font, text, x, y, textColor.getRGB());
    }

    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;

        int stringWidth = mc.font.width(text);
        setWidth(stringWidth);
    }
    public void setTextColor(Color textColor) {
        this.textColor = textColor;
    }
}
