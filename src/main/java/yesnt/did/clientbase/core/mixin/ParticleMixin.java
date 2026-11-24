package yesnt.did.clientbase.core.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Particle.class)
public abstract class ParticleMixin {
    /*@Inject(method = "isAlive", at = @At("HEAD"), cancellable = true)
                    public void isAlive(CallbackInfoReturnable<Boolean> cir) {
                        ModuleManager.INSTANCE.getModules().stream()
                                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.particles.getValue())
                                .forEach(module -> cir.setReturnValue(false));
                    }
                    */
    @Inject(method = "renderCustom", at = @At("HEAD"), cancellable = true)
    public void renderCustom(PoseStack poseStack, MultiBufferSource multiBufferSource, Camera camera, float f, CallbackInfo ci) {

    }

    /*@Inject(method = "isAlive", at = @At("HEAD"), cancellable = true)
    public void render(CallbackInfoReturnable<Boolean> cir) {
        cir.cancel();
    }*/


}

