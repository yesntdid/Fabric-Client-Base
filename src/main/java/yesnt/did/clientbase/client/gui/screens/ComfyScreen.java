package yesnt.did.clientbase.client.gui.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.awt.*;

import static yesnt.did.clientbase.core.Globals.mc;

public class ComfyScreen extends Screen {
    public static ComfyScreen INSTANCE = new ComfyScreen();

    protected ComfyScreen() {
        super(Component.literal("BaseGUI"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        graphics.fill(
                0,
                0,
                mc.getWindow().getWidth(),
                mc.getWindow().getHeight(),
                new Color(0,0,0, 98).getRGB()
        );
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
