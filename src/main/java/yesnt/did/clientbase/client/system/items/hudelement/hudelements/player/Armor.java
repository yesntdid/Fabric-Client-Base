package yesnt.did.clientbase.client.system.items.hudelement.hudelements.player;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NullSetting;
import yesnt.did.clientbase.core.util.utils.InventoryUtils;

import java.awt.*;

public class Armor extends HudElement {
    enum hotbarModes {hunger, health}
    enum orderModes {normal, reverse}

    private final BooleanSetting hotbarLock = new BooleanSetting("HotbarLock", "Locks the position to above your hotbar.", false);
    private final EnumSetting<hotbarModes> hotbarMode = new  EnumSetting<>("HotbarMode", "Where to render your armor.", hotbarModes.hunger);
    private final NullSetting offsets = new NullSetting("Offsets", "Offsets the position depending on toggled offsets.");
    private final BooleanSetting bubbles = new BooleanSetting("Bubbles", "Sets position to above the bubbles when underwater.", false);
    private final BooleanSetting creative = new BooleanSetting("Creative", "Sets position to right above the hotbar when in creative or spectator mode.", false);

    private final EnumSetting<orderModes> order = new EnumSetting<>("Order", "How to order your armor.", orderModes.normal);

    public boolean showingBubbles = false;

    public Armor() {
        super("Armor", "Displays your armor.", HudCategory.PLAYER);

        offsets.registerSubSettings(
                bubbles,
                creative
        );

        hotbarLock.registerSubSettings(
                hotbarMode,
                offsets
        );
        registerSettings(
                hotbarLock,
                order
        );

        setWidth(70);
        setHeight(16);
    }

    @Override
    public void onRender(GuiGraphics graphics, DeltaTracker deltaTracker) {
        graphics.pose().pushPose();
        graphics.pose().translate(0, 0, 1000);

        assert mc.player != null;

        int hotXHunger = mc.getWindow().getGuiScaledWidth() / 2 + 14;
        int hotXHealth = mc.getWindow().getGuiScaledWidth() / 2 - 14 - width;
        int hotY;

        int maxAirSupply = mc.player.getMaxAirSupply();
        int clamped = Math.clamp(mc.player.getAirSupply(), 0, maxAirSupply);
        boolean eyeInFluid = mc.player.isEyeInFluid(FluidTags.WATER);

        boolean creativeSpectator = mc.player.isCreative() || mc.player.isSpectator();

        if (creativeSpectator || (!eyeInFluid && clamped == maxAirSupply)) {
            showingBubbles = false;
        }

        if (showingBubbles && bubbles.getValue()) {
            hotY = (mc.getWindow().getGuiScaledHeight() / 2) + 197;
        } else if (creative.getValue() && creativeSpectator) {
            hotY = (mc.getWindow().getGuiScaledHeight() / 2) + 220;
        } else {
            hotY = (mc.getWindow().getGuiScaledHeight() / 2) + 206;
        }


        if (hotbarLock.getValue()) {
            if (hotbarMode.getValue() == hotbarModes.hunger) {
                x = hotXHunger;
                y = hotY;
            } else if (hotbarMode.getValue() == hotbarModes.health) {
                x = hotXHealth;
                y = hotY;
            }

        }

        //System.out.println(x + " : " + y);
        //System.out.println(mc.getWindow().getGuiScaledWidth() / 2 + " : " + mc.getWindow().getGuiScaledHeight() / 2);
        int offset = 18*3;
        if (order.getValue() == orderModes.normal) {
            for (int i = 36; i < 40; i++) {
                //graphics.renderOutline((int) (x + offset), (int) y,16,16, Color.red.getRGB()); //494 : 469  480 : 263

                ItemStack itemStack = InventoryUtils.INSTANCE.getItemStack(i);
                InventoryUtils.INSTANCE.renderStackAndDecorations(graphics, globalFont, itemStack, x + offset, y);

                offset -= 18;
            }
        } else if (order.getValue() == orderModes.reverse) {
            for (int i = 39; i > 35; i--) {
                //graphics.renderOutline((int) (x + offset), (int) y,16,16, Color.red.getRGB()); 494 : 469  480 : 263

                ItemStack itemStack = InventoryUtils.INSTANCE.getItemStack(i);
                InventoryUtils.INSTANCE.renderStackAndDecorations(graphics, globalFont, itemStack, x + offset, y);

                offset -= 18;
            }
        }

        //System.out.println("Y: " + y + ", Y-center: " + (y - (mc.getWindow().getGuiScaledHeight() / 2)));

        graphics.pose().popPose();
    }

}
