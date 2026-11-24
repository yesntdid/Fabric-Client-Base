package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesnt.did.clientbase.ClientBase;

@Mixin(Minecraft.class)
public class TickMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    public void onTick(CallbackInfo ci){
        ClientBase.INSTANCE.onTick();
        //HudScreen.INSTANCE.onTick();
    }
}
