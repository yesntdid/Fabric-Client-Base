package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesnt.did.clientbase.client.system.items.module.modules.world.InventoryPause;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import static yesnt.did.clientbase.core.Globals.mc;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeInventoryMixin {
	@Inject(method = "isPauseScreen", at = @At("HEAD"), cancellable = true)
    public void isPauseScreen(CallbackInfoReturnable<Boolean> cir) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof InventoryPause invPause && invPause.enabled())
                .forEach(invPause -> {
                    if (mc.screen instanceof CreativeModeInventoryScreen) {
                        cir.setReturnValue(true);
                    }
                });
    }
}
