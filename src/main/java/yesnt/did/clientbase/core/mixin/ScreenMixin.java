package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesnt.did.clientbase.client.system.items.module.modules.render.NoRender;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

@Mixin(Screen.class)
public abstract class ScreenMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"))
    public void renderBackground(GuiGraphics guiGraphics, int i, int j, float f, CallbackInfo ci) {

    }
    @Inject(method = "renderTransparentBackground", at = @At("HEAD"), cancellable = true)
    public void renderBackground(GuiGraphics guiGraphics, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.uiBg.getValue())
                .forEach(noRender -> ci.cancel());
    }
}
