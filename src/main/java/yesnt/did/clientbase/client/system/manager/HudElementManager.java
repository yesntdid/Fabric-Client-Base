package yesnt.did.clientbase.client.system.manager;

import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.hudelement.hudelements.player.Armor;
import yesnt.did.clientbase.client.system.items.hudelement.hudelements.player.Coords;
import yesnt.did.clientbase.client.system.items.hudelement.hudelements.misc.ModuleList;


import java.util.ArrayList;
import java.util.List;

public class HudElementManager {
    public static HudElementManager INSTANCE = new HudElementManager();

    public List<HudElement> hudElements = new ArrayList<>();

    public HudElementManager() {
        addModules();
    }

    public List<HudElement> getHudElements() {
        return hudElements;
    }

    public List<HudElement> getEnabledHudElements() {
        List<HudElement> toggledElements = new ArrayList<>();
        for (HudElement element : hudElements) {
            if (element.enabled()) {
                toggledElements.add(element);
            }
        }
        return toggledElements;
    }

    public List<HudElement> getHudElementsInCategory(HudElement.HudCategory category) {
        List<HudElement> elements = new ArrayList<>();
        for (HudElement element : this.hudElements) {
            if (element.getCategory() == category) {
                elements.add(element);
            }
        }
        return elements;
    }

    public void addModules() {
        /*
         * Combat
         */

        /*
         * Player
         */
        hudElements.add(new Armor());
        hudElements.add(new Coords());

        /*
         * Miscellaneous
         */
        hudElements.add(new ModuleList());
    }
}
