package yesnt.did.clientbase;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.system.items.hudelement.HudElement;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.BindSetting;
import yesnt.did.clientbase.client.system.manager.HudElementManager;
import yesnt.did.clientbase.client.system.manager.ModuleManager;
import yesnt.did.clientbase.core.Globals;
import yesnt.did.clientbase.core.util.utils.RenderBoxUtils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;


public class ClientBase implements ModInitializer, Globals {
    public static ClientBase INSTANCE = new ClientBase();
    public static final String MOD_ID = "clientbase";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public boolean initialized = false;

    ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();

    @Override
    public void onInitialize() {
        //FileUtils.INSTANCE.createFiles();

        initialized = true;
        LOGGER.info("clientBase loaded");
        WorldRenderEvents.AFTER_TRANSLUCENT.register(context -> {
            for (ToggleableModule toggleableModule : ModuleManager.INSTANCE.getEnabledModules()) {
                if (RenderBoxUtils.class.isAssignableFrom(toggleableModule.getClass())) {
                    ((RenderBoxUtils) toggleableModule).render(context);
                }
            }
        });

        /*executorService.scheduleAtFixedRate(() -> {
            FileUtils.INSTANCE.saveConfig();
        },AutoSave.interval.getValue(), AutoSave.interval.getValue(), TimeUnit.MINUTES);
        */
    }

    public void onKeyPress(int key, int action) {
        if (action == GLFW.GLFW_PRESS) {
            if (key == GLFW.GLFW_KEY_R) {
                mc.setScreen(BaseGUI.INSTANCE);
            }
            /*if (key == GLFW.GLFW_KEY_X) {
                FileUtils.INSTANCE.saveConfig();
            } else if (key == GLFW.GLFW_KEY_C) {
                FileUtils.INSTANCE.loadConfig();
            }*/



            for (ToggleableModule toggleableModule : ModuleManager.INSTANCE.getToggleableModules()) {
                for (Setting<?> setting : toggleableModule.getSettings()) {
                    if (setting instanceof BindSetting bindSetting && key == bindSetting.getValue()) {
                        if (mc.screen != null) return;

                        if (toggleableModule.bindSetting == bindSetting && key == toggleableModule.bindSetting.getValue())
                            toggleableModule.toggle();
                        else bindSetting.onKey(key, action);
                    }

                    //doSubSettingKeyPress(setting, key, action);
                }
            }
        }
    }
    public void doSubSettingKeyPress(Setting<?> subSetting, int key, int action) {
        for (Setting<?> subSettings : subSetting.getSubSettings()) {
            if (subSetting instanceof BindSetting bindSetting && key == bindSetting.getValue()) {
                bindSetting.onKey(key, action);
            }
            //doSubSettingKeyPress(subSettings, key, action);
        }
    }

    public void onTick() {
        for (ToggleableModule toggleableModule : ModuleManager.INSTANCE.getEnabledModules()) {
            if (mc.level != null) {
                toggleableModule.onTick();
            }
            for (Setting<?> setting : toggleableModule.getSettings()) {
                setting.onTick();
                doSubSettingTicks(setting);
            }
        }
        for (HudElement hudElement : HudElementManager.INSTANCE.getEnabledHudElements()) {
            if (mc.level != null) {
                hudElement.onTick();
                hudElement.checkPos();
            }
            for (Setting<?> setting : hudElement.getSettings()) {
                setting.onTick();
                doSubSettingTicks(setting);
            }
        }

    }
    public void doSubSettingTicks(Setting<?> subSetting) {
        for (Setting<?> subSettings : subSetting.getSubSettings()) {
            subSettings.onTick();

            doSubSettingTicks(subSettings);
        }
    }
}
