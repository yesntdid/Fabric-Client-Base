package yesnt.did.clientbase.client.system.items.hudelement.hudelements.misc;

import yesnt.did.clientbase.client.system.items.hudelement.ListHudElement;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;
import yesnt.did.clientbase.client.system.manager.ModuleManager;

import java.util.*;


public class ModuleList extends ListHudElement {
    private enum sortModes {length, alphabetically, none}
    private final EnumSetting<sortModes> sortMode = new EnumSetting<>("SortMode", "What mode to sort the array list.", sortModes.length);

    private final List<String> moduleList = new ArrayList<>();
    private List<String> sortedModuleList = new ArrayList<>();
    private final List<String> lengthList = new ArrayList<>();
    private List<String> names = new ArrayList<>();

    public ModuleList() {
        super("ArrayList", "Shows list of enabled modules.", HudCategory.MISC);

        registerSettings(sortMode);

        setList(moduleList);
    }

    @Override
    public void onTick() {
        setList(theList());
    }

    public List<String> theList() {
        moduleList.clear();
        sortedModuleList.clear();
        lengthList.clear();
        names.clear();
        for (Module module : ModuleManager.INSTANCE.getModules()) {
            if (module instanceof ToggleableModule toggleableModule && toggleableModule.enabled() && !toggleableModule.hiddenList) {
                moduleList.add(module.getName());
            }
        }
        sortedModuleList = moduleList;
        names = moduleList;


        if (sortMode.getValue() == sortModes.alphabetically) {
            Collections.sort(sortedModuleList);
            return sortedModuleList;
        } else if (sortMode.getValue() == sortModes.length) {
            initList();
            return lengthList;
        } else if (sortMode.getValue() == sortModes.none) {
            return moduleList;
        }

        return null;
    }

    public void initList() {
        lengthList.clear();

        sortByLength();
    }

    public  void sortByLength() {
        String longest = "";
        int index = 0;

        if (names.isEmpty()) return;

        for (String module : names) {
            if (module.length() > longest.length()) {
                longest = module;
                index = names.indexOf(module);
            }
        }

        names.remove(index);
        lengthList.add(longest);

        if (!names.isEmpty()) sortByLength();
    }
}
