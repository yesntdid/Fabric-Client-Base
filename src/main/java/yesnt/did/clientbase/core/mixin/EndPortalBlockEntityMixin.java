package yesnt.did.clientbase.core.mixin;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.TheEndPortalBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesnt.did.clientbase.client.system.items.module.modules.world.EndPortalFix;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

@Mixin(TheEndPortalBlockEntity.class)
public class EndPortalBlockEntityMixin {
    @Inject(method = "shouldRenderFace", at = @At(value = "HEAD"), cancellable = true)
    private void shouldRenderFace(Direction direction, CallbackInfoReturnable<Boolean> cir) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof EndPortalFix eFix && eFix.enabled())
                .forEach(eFix -> {
                    if (((EndPortalFix) eFix).ePortalMode.getValue() != EndPortalFix.modes.Default) {
                        cir.setReturnValue(true);
                    } else {
                        cir.setReturnValue(direction == Direction.UP);
                    }
                });
    }
}
