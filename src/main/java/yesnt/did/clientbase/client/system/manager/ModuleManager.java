package yesnt.did.clientbase.client.system.manager;

import yesnt.did.clientbase.client.system.items.hudelement.HudElement.HudCategory;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.Module.ModuleCategory;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.module.modules.baritone.Settings;
import yesnt.did.clientbase.client.system.items.module.modules.chat.DimensionLogger;
import yesnt.did.clientbase.client.system.items.module.modules.chat.HelloWorld;
import yesnt.did.clientbase.client.system.items.module.modules.chat.TestModule;
import yesnt.did.clientbase.client.system.items.module.modules.chat.another;
import yesnt.did.clientbase.client.system.items.module.modules.client.*;
import yesnt.did.clientbase.client.system.items.module.modules.combat.AutoTotem;
import yesnt.did.clientbase.client.system.items.module.modules.movement.*;
import yesnt.did.clientbase.client.system.items.module.modules.player.NoFall;
import yesnt.did.clientbase.client.system.items.module.modules.render.*;
import yesnt.did.clientbase.client.system.items.module.modules.world.EndPortalFix;
import yesnt.did.clientbase.client.system.items.module.modules.world.InventoryPause;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModuleManager {
    public static ModuleManager INSTANCE = new ModuleManager();
    public List<Module> modules = new ArrayList<>();
    public List<ToggleableModule> toggleableModules = new ArrayList<>();

    public ModuleManager() {
        addModules();

        for (Module module : modules) {
            if (module instanceof ToggleableModule toggleableModule) {
                toggleableModules.add(toggleableModule);
            }
        }
    }

    public List<Module> getModules() {
        return modules;
    }
    public List<ToggleableModule> getToggleableModules() {
        return toggleableModules;
    }

    public List<ToggleableModule> getEnabledModules() {
        List<ToggleableModule> toggledModules = new ArrayList<>();
        for (Module module : modules) {
            if (module instanceof ToggleableModule toggleableModule) {
                if (toggleableModule.enabled()) {
                    toggledModules.add(toggleableModule);
                }
            }
        }
        return toggledModules;
    }

    public List<Module> getModulesInCategory(ModuleCategory category) {
        System.out.println("Getting the modules");
        List<Module> modulesInCategory = new ArrayList<>();
        System.out.println("created empty modules list");
        for (Module module : this.modules) {
            System.out.println("check for modules in modules list");
            if (module.getModuleCategory() == category) {
                modulesInCategory.add(module);
                System.out.println("add modules in specific category to modules category list");
            }
        }

        List<String> moduleNameList = new ArrayList<>();
        for (Module module : modulesInCategory) {
            moduleNameList.add(module.getName());
        }
        Collections.sort(moduleNameList);

        for (Module module : modulesInCategory) {
            int index = moduleNameList.indexOf(module.getName());

            modulesInCategory.remove(module);
            modulesInCategory.set(index, module);
        }

        return modulesInCategory;
    }
    public List<Module> getModulesInCategory(HudCategory category) {
        List<Module> modules = new ArrayList<>();
        for (Module module : this.modules) {
            if (module.getHudCategory() == category) {
                modules.add(module);
            }
        }
        return modules;
    }

    public void addModules() {
        /*
         * Chat
         */
        modules.add(new HelloWorld());
        modules.add(new TestModule());
        modules.add(new another());
        modules.add(new DimensionLogger());

        /*
         * Combat
         */
        modules.add(new AutoTotem());

        /*
         * Movement
         */
        modules.add(new Flight());
        modules.add(new ElytraFly());
        modules.add(new Sprint());
        modules.add(new InventoryMove());
        modules.add(new AutoWalk());

        /*
         * Miscellaneous
         */

        /*
         * Player
         */
        modules.add(new NoFall());

        /*
         * Render
         */
        modules.add(new FullBright());
        modules.add(new NoRender());
        modules.add(new Zoom());
        modules.add(new BossBar());
        modules.add(new SelfPose());
        modules.add(new ESP());

        /*
         * World
         */
        modules.add(new EndPortalFix());
        modules.add(new InventoryPause());

        /*
         * Client
         */
        modules.add(new BaseClient());
        modules.add(new ComfyGUI());
        modules.add(new HudEditor());
        modules.add(new AutoSave());
        modules.add(new WinScreen());

        /*
         * Baritone
         */
        modules.add(new Settings());
    }
}
