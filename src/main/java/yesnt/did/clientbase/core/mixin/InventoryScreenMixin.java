package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesnt.did.clientbase.client.system.items.module.modules.world.InventoryPause;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.awt.*;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {
    @Inject(method = "renderBg", at = @At("HEAD"))
    public void renderBg(GuiGraphics guiGraphics, float f, int i, int j, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof InventoryPause invPause && invPause.enabled() && invPause.comfyInventory.getValue())
                .forEach(invPause -> guiGraphics.fill(0,0,1000,1000, new Color(0,0,0,255).getRGB()));
    }

}
