package yesnt.did.clientbase.core.mixin;

import com.google.common.collect.Maps;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;

import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.BossEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesnt.did.clientbase.client.system.items.module.modules.render.BossBar;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.util.*;

import static yesnt.did.clientbase.core.Globals.mc;

@Mixin(BossHealthOverlay.class)
public class BossHealthOverlayMixin {
    @Shadow
    final Map<UUID, LerpingBossEvent> events = Maps.newLinkedHashMap();
    @Shadow
    private static final ResourceLocation[] BAR_BACKGROUND_SPRITES = new ResourceLocation[]{ResourceLocation.withDefaultNamespace("boss_bar/pink_background"), ResourceLocation.withDefaultNamespace("boss_bar/blue_background"), ResourceLocation.withDefaultNamespace("boss_bar/red_background"), ResourceLocation.withDefaultNamespace("boss_bar/green_background"), ResourceLocation.withDefaultNamespace("boss_bar/yellow_background"), ResourceLocation.withDefaultNamespace("boss_bar/purple_background"), ResourceLocation.withDefaultNamespace("boss_bar/white_background")};
    @Shadow
    private static final ResourceLocation[] BAR_PROGRESS_SPRITES = new ResourceLocation[]{ResourceLocation.withDefaultNamespace("boss_bar/pink_progress"), ResourceLocation.withDefaultNamespace("boss_bar/blue_progress"), ResourceLocation.withDefaultNamespace("boss_bar/red_progress"), ResourceLocation.withDefaultNamespace("boss_bar/green_progress"), ResourceLocation.withDefaultNamespace("boss_bar/yellow_progress"), ResourceLocation.withDefaultNamespace("boss_bar/purple_progress"), ResourceLocation.withDefaultNamespace("boss_bar/white_progress")};
    @Shadow
    private static final ResourceLocation[] OVERLAY_BACKGROUND_SPRITES = new ResourceLocation[]{ResourceLocation.withDefaultNamespace("boss_bar/notched_6_background"), ResourceLocation.withDefaultNamespace("boss_bar/notched_10_background"), ResourceLocation.withDefaultNamespace("boss_bar/notched_12_background"), ResourceLocation.withDefaultNamespace("boss_bar/notched_20_background")};
    @Shadow
    private static final ResourceLocation[] OVERLAY_PROGRESS_SPRITES = new ResourceLocation[]{ResourceLocation.withDefaultNamespace("boss_bar/notched_6_progress"), ResourceLocation.withDefaultNamespace("boss_bar/notched_10_progress"), ResourceLocation.withDefaultNamespace("boss_bar/notched_12_progress"), ResourceLocation.withDefaultNamespace("boss_bar/notched_20_progress")};

    @Unique
    Map<String, LerpingBossEvent> nameToEventW;
    @Unique
    Map<String, LerpingBossEvent> nameToEventD;
    @Unique
    Map<String, Integer> nameAmountsW;
    @Unique
    Map<String, Integer> nameAmountsD;
    @Unique
    Map<String, Boolean> nameLists;
    @Unique
    List<String> nameListW;
    @Unique
    List<String> nameListD;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void render(GuiGraphics guiGraphics, CallbackInfo ci) {
        ModuleManager.INSTANCE.toggleableModules.stream()
                .filter(module -> module instanceof BossBar)
                .forEach(module -> {
                    if (((BossBar) module).mode.getValue().equals(BossBar.modes.Hide) && module.enabled()) {
                        ci.cancel();
                    } else if (((BossBar) module).mode.getValue().equals(BossBar.modes.Stack) && module.enabled()) {
                        renderStackedItems(guiGraphics);
                        ci.cancel();
                    } else if (((BossBar) module).mode.getValue().equals(BossBar.modes.Normal) || !module.enabled()) {
                        renderItems(guiGraphics);
                        ci.cancel();
                    }
                });

    }
    @Unique
    public void renderItems(GuiGraphics guiGraphics) {
        if (!events.isEmpty()) {
            ProfilerFiller profilerFiller = Profiler.get();
            profilerFiller.push("bossHealth");

            int i = guiGraphics.guiWidth();
            int j = 12;

            for(LerpingBossEvent lerpingBossEvent : events.values()) {
                int k = i / 2 - 91;
                int x = mc.getWindow().getGuiScaledWidth() /  2;
                int y = j - 9;
                Component component = lerpingBossEvent.getName();

                drawBar(guiGraphics, k, j, lerpingBossEvent);
                guiGraphics.drawCenteredString(mc.font, component, x, y, 16777215);

                j += 10 + 9;
                if (j >= guiGraphics.guiHeight() / 3 && BossBar.limit.getValue() == false) {
                    break;
                }
            }

            profilerFiller.pop();
        }
    }
    @Unique
    public void renderStackedItems(GuiGraphics guiGraphics) {
        if (!events.isEmpty()) {
            ProfilerFiller profilerFiller = Profiler.get();
            profilerFiller.push("bossHealth");

            int i = guiGraphics.guiWidth();
            int j = 12;

            nameToEventW = new HashMap<>();
            nameToEventD = new HashMap<>();
            nameAmountsW = new HashMap<>();
            nameAmountsD = new HashMap<>();
            nameLists = new HashMap<>();
            nameListW = new ArrayList<>();
            nameListD = new ArrayList<>();


            for(LerpingBossEvent lerpingBossEvent : events.values()) {
                String name = lerpingBossEvent.getName().getString();

                boolean isWither = !lerpingBossEvent.shouldCreateWorldFog() &&
                        lerpingBossEvent.shouldDarkenScreen() &&
                        !lerpingBossEvent.shouldPlayBossMusic();
                boolean isDragon = lerpingBossEvent.shouldCreateWorldFog() &&
                        !lerpingBossEvent.shouldDarkenScreen() &&
                        lerpingBossEvent.shouldPlayBossMusic();

                if (isWither) {
                    if (!nameListW.contains(name)) {
                        nameListW.add(name);
                        nameLists.put(name, true);
                        nameToEventW.put(name, lerpingBossEvent);
                    }
                    nameAmountsW.put(name, nameAmountsW.getOrDefault(name, 0) + 1);
                } else if (isDragon) {
                    if (!nameListD.contains(name)) {
                        nameListD.add(name);
                        nameLists.put(name, false);
                        nameToEventD.put(name, lerpingBossEvent);
                    }
                    nameAmountsD.put(name, nameAmountsD.getOrDefault(name, 0) + 1);
                }
            }



            for (String name : nameLists.keySet()) {
                int k = i / 2 - 91;
                int x = mc.getWindow().getGuiScaledWidth() /  2;
                int y = j - 9;

                if (nameToEventW.get(name) != null && nameLists.get(name) == true) {
                    Component size = Component.literal("x" + nameAmountsW.get(name)).withStyle(ChatFormatting.GRAY);
                    Component component = nameAmountsW.get(name) <= 1? Component.literal(name) : Component.literal(name).append(size);

                    drawBar(guiGraphics, k, j, nameToEventW.get(name));
                    guiGraphics.drawCenteredString(mc.font, component, x, y, 16777215);
                } else if (nameToEventD.get(name) != null && nameLists.get(name) == false) {
                    Component size = Component.literal("x" + nameAmountsD.get(name)).withStyle(ChatFormatting.GRAY);
                    Component component = nameAmountsD.get(name) <= 1? Component.literal(name) : Component.literal(name).append(size);

                    drawBar(guiGraphics, k, j, nameToEventD.get(name));
                    guiGraphics.drawCenteredString(mc.font, component, x, y, 16777215);
                }

                j += 10 + 9;
                if (j >= guiGraphics.guiHeight() / 3 && BossBar.limit.getValue() == false) {
                    break;
                }
            }

            nameToEventW.clear();
            nameToEventD.clear();
            nameAmountsW.clear();
            nameAmountsD.clear();
            nameLists.clear();
            nameListW.clear();
            nameListD.clear();
            profilerFiller.pop();
        }
    }
    @Unique
    private void drawBar(GuiGraphics guiGraphics, int i, int j, BossEvent bossEvent) {
        this.drawBar(guiGraphics, i, j, bossEvent, 182, BAR_BACKGROUND_SPRITES, OVERLAY_BACKGROUND_SPRITES);
        int k = Mth.lerpDiscrete(bossEvent.getProgress(), 0, 182);
        if (k > 0) {
            this.drawBar(guiGraphics, i, j, bossEvent, k, BAR_PROGRESS_SPRITES, OVERLAY_PROGRESS_SPRITES);
        }

    }
    @Shadow
    private void drawBar(GuiGraphics guiGraphics, int i, int j, BossEvent bossEvent, int k, ResourceLocation[] resourceLocations, ResourceLocation[] resourceLocations2) {
        guiGraphics.blitSprite(RenderType::guiTextured, resourceLocations[bossEvent.getColor().ordinal()], 182, 5, 0, 0, i, j, k, 5);
        if (bossEvent.getOverlay() != BossEvent.BossBarOverlay.PROGRESS) {
            guiGraphics.blitSprite(RenderType::guiTextured, resourceLocations2[bossEvent.getOverlay().ordinal() - 1], 182, 5, 0, 0, i, j, k, 5);
        }

    }
}
