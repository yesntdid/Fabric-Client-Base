package yesnt.did.clientbase.client.gui.guis.hudeditor.elements;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.manager.HudElementManager;

public class HudItems {
    public static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        for (HudElement hudElement : HudElementManager.INSTANCE.getEnabledHudElements()) {
            hudElement.onRender(graphics, deltaTracker);
        }
    }
}
