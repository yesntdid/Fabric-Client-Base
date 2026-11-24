package yesnt.did.clientbase.core.mixin;

import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientboundDamageEventPacket.class)
public class PacketMixin {
    @Inject(method = "getSource", at = @At("RETURN"), cancellable = true)
    public void idk(Level level, CallbackInfoReturnable<DamageSource> cir) {
    }
}
