package yesnt.did.clientbase.core.mixin;

import net.minecraft.world.BossEvent.BossBarColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Arrays;

@Mixin(BossBarColor.class)
public class BossBarColorMixin {
    @Inject(method = "values", at = @At("HEAD"), cancellable = true)
    private static void color(CallbackInfoReturnable<BossBarColor[]> cir) {
        BossBarColor[] oldColors = BossBarColor.values();
        BossBarColor[] newColors = Arrays.copyOf(oldColors, oldColors.length + 1);
        newColors[newColors.length - 1] = BossBarColor.byName("black");

        cir.setReturnValue(newColors);
    }
}
