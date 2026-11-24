package yesnt.did.clientbase.core.util.utils;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import yesnt.did.clientbase.core.Globals;
import yesnt.did.clientbase.core.util.Util;

public class InventoryUtils extends Util {
    public static InventoryUtils INSTANCE = new InventoryUtils();

    public InventoryUtils() {

    }

    /**
     * ********** Inventory Menu ***********
     * | 5 | Head                         Crafting Grid     Crafting output
     * | 6 | ChestPlate                     | 1 | 2 |   -->   | 0 |
     * | 7 | Leggings                       | 3 | 4 |
     * | 8 | Boots         | 45 | Offhand
     *
     *                  Inventory
     * |  9 | 10 | 11 | 12 | 13 | 14 | 15 | 16 | 17 |
     * | 18 | 19 | 20 | 21 | 22 | 23 | 24 | 25 | 26 |
     * | 27 | 28 | 29 | 30 | 31 | 32 | 33 | 34 | 35 |
     *
     *                   Hotbar
     * | 36 | 37 | 38 | 39 | 40 | 41 | 42 | 43 | 44 |
     */




     /**
     * ************* Get Inventory ***************
     * | 39 | Head                         Crafting Grid     Crafting output
     * | 38 | ChestPlate                     | N | N |   -->   | N |
     * | 37 | Leggings                       | N | N |
     * | 36 | Boots         | 40 | Offhand
     *
     *                  Inventory
     * |  9 | 10 | 11 | 12 | 13 | 14 | 15 | 16 | 17 |
     * | 18 | 19 | 20 | 21 | 22 | 23 | 24 | 25 | 26 |
     * | 27 | 28 | 29 | 30 | 31 | 32 | 33 | 34 | 35 |
     *
     *                   Hotbar
     * |  0 |  1 |  2 |  3 |  4 |  5 |  6 |  7 |  8 |
     *
     */

     public ItemStack getItemStack(int slot) {
         assert mc.player != null;
         return mc.player.getInventory().getItem(slot);
     }


     ///***************** Universal *****************
    public void clickSlot(int slot, int button) {
        assert mc.player != null && mc.gameMode != null;
        mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, slot, button, ClickType.PICKUP, mc.player);
    }
    public void clickSlot(int slot, int button, ClickType clickType) {
        assert mc.player != null && mc.gameMode != null;
        mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, slot, button, clickType, mc.player);
    }

    public void renderStack(GuiGraphics graphics, ItemStack itemStack,  int x, int y) {
        graphics.renderItem(itemStack, x, y);
    }
    public void renderStackAndDecorations(GuiGraphics graphics, Font font, ItemStack itemStack, int x, int y) {
        graphics.renderItem(itemStack, x, y);
        graphics.renderItemDecorations(font, itemStack, x, y);
    }
}
 