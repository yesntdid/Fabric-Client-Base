package yesnt.did.clientbase.core.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;
import net.minecraft.world.BossEvent.BossBarColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesnt.did.clientbase.client.system.items.module.modules.render.BossBar;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

@Mixin(BossEvent.class)
public class BossEventMixin {
    @Unique
    boolean dragonSeen = false;
    @Unique
    boolean witherSeen = false;

    @Inject(method = "getColor", at = @At("HEAD"), cancellable = true)
    public void color(CallbackInfoReturnable<BossBarColor> cir) {
        ModuleManager.INSTANCE.modules.stream()
                .filter(module -> module instanceof BossBar bossBar && bossBar.enabled())
                .forEach(module -> {
                    BossBarColor dragonColor = null;
                    BossBarColor witherColor = null;

                    switch (((BossBar) module).dragonColor.getValue()) {
                        case Red -> dragonColor = BossBarColor.RED;
                        case Blue -> dragonColor = BossBarColor.BLUE;
                        case Pink -> dragonColor = BossBarColor.PINK;
                        case Green -> dragonColor = BossBarColor.GREEN;
                        case White -> dragonColor = BossBarColor.WHITE;
                        case Purple -> dragonColor = BossBarColor.PURPLE;
                        case Yellow -> dragonColor = BossBarColor.YELLOW;
                    }
                    switch (((BossBar) module).witherColor.getValue()) {
                        case Red -> witherColor = BossBarColor.RED;
                        case Blue -> witherColor = BossBarColor.BLUE;
                        case Pink -> witherColor = BossBarColor.PINK;
                        case Green -> witherColor = BossBarColor.GREEN;
                        case White -> witherColor = BossBarColor.WHITE;
                        case Purple -> witherColor = BossBarColor.PURPLE;
                        case Yellow -> witherColor = BossBarColor.YELLOW;
                    }

                    if (dragonSeen) {
                        cir.setReturnValue(dragonColor);
                    }
                    if (witherSeen) {
                        cir.setReturnValue(witherColor);
                    }
                });
    }

    @Inject(method = "getName", at = @At("RETURN"))
    public void id(CallbackInfoReturnable<Component> cir) {
        dragonSeen = cir.getReturnValue().getString().equals("Ender Dragon");
        witherSeen = cir.getReturnValue().getString().equals("Wither");
    }
}
