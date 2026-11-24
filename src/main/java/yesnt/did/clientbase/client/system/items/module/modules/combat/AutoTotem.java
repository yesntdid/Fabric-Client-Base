package yesnt.did.clientbase.client.system.items.module.modules.combat;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;
import yesnt.did.clientbase.core.util.utils.InventoryUtils;

public class AutoTotem extends ToggleableModule {
    InventoryUtils inventoryUtils = InventoryUtils.INSTANCE;

    private final NumberSetting<Integer> delay = new NumberSetting<>("Delay", "Delay in ticks for when to act.", 1, 0, 100);
    private final BooleanSetting force = new BooleanSetting("Force", "Forces totem into hand even if an item occupies slot.", true);
    private final BooleanSetting hotbarSearch = new BooleanSetting("Hotbar", "Searches hotbar for totems.", false);
    private final BooleanSetting creativeMode = new BooleanSetting("CreativeMode", "Makes it work in Creative mode.", false);

    private boolean pickup = true;
    private int clickDelay = -1;
    private int totemSlot = 0;
    private boolean found = false;

    public AutoTotem() {
        super("AutoTotem", "Puts a totem into your hand.", ModuleCategory.COMBAT);
        registerSettings(
                delay,
                force,
                hotbarSearch,
                creativeMode
        );
    }

    @Override
    public void onTick() {
        assert mc.player != null;

        boolean creative = !mc.player.isCreative() || creativeMode.getValue();
        boolean forceIt = mc.player.getInventory().getItem(40).isEmpty() || (force.getValue() && !mc.player.getInventory().getItem(40).is(Items.TOTEM_OF_UNDYING));

        if (creative && forceIt) {
            //sendChat("Slot 40 is empty");
            findTotem();
            putTotemInOff();
        }
    }

    public void findTotem() {
        Item totem = Items.TOTEM_OF_UNDYING;
        //if (found) return;
        if (hotbarSearch.getValue()) {
            for (int i = 0; i < 35; i++) {
                //sendChat("Searching slot " + i + " and it has " + inventoryUtils.getItemStack(i));
                if (inventoryUtils.getItemStack(i).is(totem)) {
                    totemSlot = i;
                    //System.out.println("Found totem in slot " + totemSlot + " [Hotbar]");
                    //sendChat("Found totem in slot " + totemSlot + " [Hotbar]");
                    found = true;
                }
            }
        } else {
            for (int i = 9; i < 35; i++) {
                if (inventoryUtils.getItemStack(i).is(totem)) {
                    totemSlot = i;
                    //System.out.println("Found totem in slot " + totemSlot);
                    //sendChat("Found totem in slot " + totemSlot);
                    found = true;
                }
            }
        }
    }

    public void putTotemInOff() {
        assert mc.player != null;

        if (found) {
            if (clickDelay == -1) {
                if (totemSlot >= 0 && totemSlot <= 8) {
                    totemSlot += 36;
                }
                inventoryUtils.clickSlot(totemSlot, 0);
                //System.out.println("Picked up totem from slot " + totemSlot);
                //sendChat("Picked up totem from slot " + totemSlot);
                clickDelay++;
                pickup = false;
            } else if (clickDelay == delay.getValue()) {
                inventoryUtils.clickSlot(45, 0);
                //System.out.println("Placed totem in to slot " + 45);
                //sendChat("Placed totem in to slot " + 45);
                found = false;
                pickup = true;
                clickDelay = -1;
            } else {
                //sendChat("Plus delay = " + clickDelay);
                clickDelay++;
            }
        }
    }
}