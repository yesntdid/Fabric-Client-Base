package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesnt.did.clientbase.client.system.items.module.modules.world.InventoryPause;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import static yesnt.did.clientbase.core.Globals.mc;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin {
    @Inject(method = "isPauseScreen", at = @At("HEAD"), cancellable = true)
    public void isPauseScreen(CallbackInfoReturnable<Boolean> cir) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof InventoryPause invPause && invPause.enabled())
                .forEach(invPause -> {
                    if (mc.screen instanceof InventoryScreen || mc.screen instanceof CreativeModeInventoryScreen) {
                        cir.setReturnValue(true);
                    }
                });
    }
    /*@Inject(method = "renderBg", at = @At("HEAD"))
    public void renderBg(GuiGraphics guiGraphics, float f, int i, int j, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof InventoryPause invPause && invPause.enabled() && invPause.comfyInventory.getValue())
                .forEach(invPause -> {
                	if (mc.screen instanceof InventoryScreen || mc.screen instanceof CreativeModeInventoryScreen) {
                        guiGraphics.fill(0,0,1000,1000, new Color(0,0,0,255).getRGB());
                    }
                });
    }*/
}
