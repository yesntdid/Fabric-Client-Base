package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.hudelement.hudelements.player.Armor;
import yesnt.did.clientbase.client.system.items.module.modules.render.NoRender;
import yesnt.did.clientbase.client.system.manager.HudElementManager;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

@Mixin(Gui.class)
public class HudMixin {
    @Inject(method = "render", at = @At("RETURN"))
    private void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        for (HudElement hudElement : HudElementManager.INSTANCE.getEnabledHudElements()) {
            hudElement.onRender(guiGraphics, deltaTracker);
        }
    }

    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void renderEffects(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.effects.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderArmor", at = @At("HEAD"), cancellable = true)
    private static void renderArmor(GuiGraphics guiGraphics, Player player, int i, int j, int k, int l, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.armor.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void renderCrosshair(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.crosshair.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderAirBubbles", at = @At("HEAD"), cancellable = true)
    private void renderAirBubbles(GuiGraphics guiGraphics, Player player, int i, int j, int k, CallbackInfo ci) {
        HudElementManager.INSTANCE.getHudElements().stream()
                .filter(hudElement -> hudElement instanceof Armor armor && armor.enabled())
                .forEach(armor -> ((Armor) armor).showingBubbles = true);
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.airBubbles.getValue())
                .forEach(noRender -> {
                    ci.cancel();
                    HudElementManager.INSTANCE.getHudElements().stream()
                            .filter(hudElement -> hudElement instanceof Armor armor && armor.enabled())
                            .forEach(armor -> ((Armor) armor).showingBubbles = false);
                });

        //System.out.println(ci);
    }
    @Inject(method = "renderExperienceBar", at = @At("HEAD"), cancellable = true)
    private void renderExperienceBar(GuiGraphics guiGraphics, int i, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.xpBar.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderExperienceLevel", at = @At("HEAD"), cancellable = true)
    private void renderExperienceLevel(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.xpLevel.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderHearts", at = @At("HEAD"), cancellable = true)
    private void renderHeart(GuiGraphics guiGraphics, Player player, int i, int j, int k, int l, float f, int m, int n, int o, boolean bl, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.health.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderFood", at = @At("HEAD"), cancellable = true)
    private void renderHearts(GuiGraphics guiGraphics, Player player, int i, int j, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.hunger.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderVignette", at = @At("HEAD"), cancellable = true)
    private void renderVignette(GuiGraphics guiGraphics, Entity entity, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.vignette.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderCameraOverlays", at = @At("HEAD"), cancellable = true)
    private void renderCameraOverlays(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.cameraOverlays.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderSpyglassOverlay", at = @At("HEAD"), cancellable = true)
    private void renderSpyglassOverlay(GuiGraphics guiGraphics, float f, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.spyglass.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderVehicleHealth", at = @At("HEAD"), cancellable = true)
    private void renderVehicleHealth(GuiGraphics guiGraphics, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.vehicleHealth.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderJumpMeter", at = @At("HEAD"), cancellable = true)
    private void renderJumpMeter(PlayerRideableJumping playerRideableJumping, GuiGraphics guiGraphics, int i, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.jumpMeter.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderSavingIndicator", at = @At("HEAD"), cancellable = true)
    private void renderSavingIndicator(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.saveIndicator.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
    private void renderPortalOverlay(GuiGraphics guiGraphics, float f, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.portal.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void renderScoreboardSidebar(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.scoreboard.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderSlot", at = @At("HEAD"), cancellable = true)
    private void renderSlot(GuiGraphics guiGraphics, int i, int j, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int k, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.hotbarItems.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderConfusionOverlay", at = @At("HEAD"), cancellable = true)
    private void renderConfusionOverlay(GuiGraphics guiGraphics, float f, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.nausea.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderHotbarAndDecorations", at = @At("HEAD"), cancellable = true)
    private void renderHotbarAndDecorations(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.hotbar.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void renderOverlayMessage(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.messageOverlays.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderSelectedItemName", at = @At("HEAD"), cancellable = true)
    private void renderSelectedItemName(GuiGraphics guiGraphics, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.selectedItem.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderTitle", at = @At("HEAD"), cancellable = true)
    private void renderTitle(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.title.getValue())
                .forEach(noRender -> ci.cancel());
    }
    @Inject(method = "renderSleepOverlay", at = @At("HEAD"), cancellable = true)
    private void renderSleepOverlay(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ModuleManager.INSTANCE.getModules().stream()
                .filter(module -> module instanceof NoRender noRender && noRender.enabled() && noRender.sleep.getValue())
                .forEach(noRender -> ci.cancel());
    }
}
