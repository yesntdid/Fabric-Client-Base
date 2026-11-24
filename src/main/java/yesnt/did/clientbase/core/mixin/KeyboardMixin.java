package yesnt.did.clientbase.core.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.client.gui.screens.achievement.StatsScreen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.inventory.*;
import net.minecraft.client.gui.screens.multiplayer.ServerLinksScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.reporting.ReportPlayerScreen;
import net.minecraft.client.gui.screens.social.SocialInteractionsScreen;
import net.minecraft.client.gui.screens.telemetry.TelemetryInfoScreen;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesnt.did.clientbase.ClientBase;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.gui.screens.ComfyScreen;
import yesnt.did.clientbase.client.gui.screens.HudScreen;
import yesnt.did.clientbase.client.system.items.module.modules.movement.InventoryMove;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import static yesnt.did.clientbase.core.Globals.mc;

@Mixin(KeyboardHandler.class)
public class KeyboardMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    public void onKeyPress(long window, int keyCode, int scancode, int action, int modifiers, CallbackInfo info) {
        ClientBase.INSTANCE.onKeyPress(keyCode, action);

        ModuleManager.INSTANCE.getModules().stream()
                .filter(module ->
                        module instanceof InventoryMove IMove && IMove.enabled()
                )
                .forEach(IMove -> {

                    boolean inInventory = ((InventoryMove) IMove).inventory.getValue() &&
                            mc.screen instanceof MerchantScreen ||
                            mc.screen instanceof InventoryScreen ||
                            mc.screen instanceof HorseInventoryScreen ||
                            mc.screen instanceof CreativeModeInventoryScreen;

                    boolean inGUIs = ((InventoryMove) IMove).gui.getValue() &&
                            mc.screen instanceof BaseGUI ||
                            mc.screen instanceof HudScreen ||
                            mc.screen instanceof ComfyScreen;

                    boolean inMenus = ((InventoryMove) IMove).menus.getValue() &&
                            mc.screen instanceof WinScreen ||
                            mc.screen instanceof PauseScreen ||
                            mc.screen instanceof StatsScreen ||
                            mc.screen instanceof OptionsScreen ||
                            mc.screen instanceof OptionsSubScreen ||
                            mc.screen instanceof ServerLinksScreen ||
                            mc.screen instanceof AdvancementsScreen ||
                            mc.screen instanceof ReportPlayerScreen ||
                            mc.screen instanceof PackSelectionScreen ||
                            mc.screen instanceof TelemetryInfoScreen ||
                            mc.screen instanceof SocialInteractionsScreen ||
                            mc.screen instanceof CreditsAndAttributionScreen;

                    boolean inContainers = ((InventoryMove) IMove).containers.getValue() &&
                            mc.screen instanceof LoomScreen ||
                            mc.screen instanceof AnvilScreen ||
                            mc.screen instanceof BeaconScreen ||
                            mc.screen instanceof SmokerScreen ||
                            mc.screen instanceof HopperScreen ||
                            mc.screen instanceof FurnaceScreen ||
                            mc.screen instanceof CrafterScreen ||
                            mc.screen instanceof CraftingScreen ||
                            mc.screen instanceof SmithingScreen ||
                            mc.screen instanceof BookViewScreen ||
                            mc.screen instanceof ContainerScreen ||
                            mc.screen instanceof DispenserScreen ||
                            mc.screen instanceof ShulkerBoxScreen ||
                            mc.screen instanceof GrindstoneScreen ||
                            mc.screen instanceof EnchantmentScreen ||
                            mc.screen instanceof StonecutterScreen ||
                            mc.screen instanceof BrewingStandScreen ||
                            mc.screen instanceof BlastFurnaceScreen ||
                            mc.screen instanceof CartographyTableScreen;

                    boolean inChat = ((InventoryMove) IMove).chat.getValue()  &&
                            mc.screen instanceof ChatScreen;

                    boolean inTextEdit = ((InventoryMove) IMove).textEdits.getValue() &&
                            mc.screen instanceof SignEditScreen ||
                            mc.screen instanceof BookEditScreen ||
                            mc.screen instanceof JigsawBlockEditScreen ||
                            mc.screen instanceof CommandBlockEditScreen ||
                            mc.screen instanceof StructureBlockEditScreen ||
                            mc.screen instanceof MinecartCommandBlockEditScreen;

                    if (inInventory || inGUIs || inMenus || inContainers || inChat || inTextEdit) {
                        if (keyCode == GLFW.GLFW_KEY_W) {
                            mc.options.keyUp.setDown(true);
                        }
                        if (keyCode == GLFW.GLFW_KEY_S) {
                            mc.options.keyDown.setDown(true);
                        }
                        if (keyCode == GLFW.GLFW_KEY_A) {
                            mc.options.keyLeft.setDown(true);
                        }
                        if (keyCode == GLFW.GLFW_KEY_D) {
                            mc.options.keyRight.setDown(true);
                        }
                        if (keyCode == GLFW.GLFW_KEY_SPACE) {
                            mc.options.keyJump.setDown(true);
                        }
                        if (keyCode == GLFW.GLFW_KEY_LEFT_SHIFT && ((InventoryMove) IMove).crouch.getValue()) {
                            mc.options.keyShift.setDown(true);
                        }
                    }
                });
    }
}
