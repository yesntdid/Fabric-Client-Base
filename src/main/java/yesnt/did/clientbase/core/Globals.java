package yesnt.did.clientbase.core;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;

public interface Globals {
    Minecraft mc = Minecraft.getInstance();
    Font globalFont = mc.font;
}
