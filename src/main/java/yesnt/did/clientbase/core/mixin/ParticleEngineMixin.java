package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesnt.did.clientbase.client.system.items.module.modules.render.NoRender;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

@Mixin(ParticleEngine.class)
public class ParticleEngineMixin {
    @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    public void createParticle(ParticleOptions particleOptions, double d, double e, double f, double g, double h, double i, CallbackInfoReturnable<Particle> cir) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.particles.getValue())
                .forEach(module -> cir.cancel());
    }
}
