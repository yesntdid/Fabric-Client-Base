package yesnt.did.clientbase.client.gui.guis;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.sounds.SoundEvents;
import yesnt.did.clientbase.core.Globals;

public abstract class Element implements Globals {

    public int x,y,width,height,offsetX,offsetY;
    public boolean extended;

    public Element() {

    }

    public void toggleExtend() {
        extended = !extended;
    }
    public void setExtended(boolean extended) {
        this.extended = extended;
    }
    public void playClickSound() {
        if (mc.level != null && mc.player != null) {
            mc.player.playSound(SoundEvents.DISPENSER_DISPENSE);
        }
    }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {

    }
    public void mouseClicked(double mouseX, double mouseY, int button) {

    }
    public void mouseReleased(double mouseX, double mouseY, int button) {

    }
    public void mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {

    }
    public void keyPressed(int keyCode, int scanCode, int modifiers) {

    }
    public void keyReleased(int keyCode, int scanCode, int modifiers) {

    }
    public void mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {

    }
    public abstract boolean isHovered(double mouseX, double mouseY);
}
