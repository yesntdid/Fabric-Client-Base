package yesnt.did.clientbase.client.system.items.module.modules.render;

import com.mojang.blaze3d.platform.InputConstants;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;

public class Zoom extends ToggleableModule {
    BooleanSetting smoothCam = new BooleanSetting("SmoothCam", "Makes the camera movement smooth.", true);
    BooleanSetting hold = new BooleanSetting("Hold", "Hold down the key bind to zoom.", false);

    int prevFov;

    public Zoom() {
        super("Zoom", "Zooms in.", ModuleCategory.RENDER);

        this.bindSetting.onChange(this::smoothenCam);

        registerSettings();
    }

    public void smoothenCam() {
        if (smoothCam.getValue()) {
            InputConstants.Key key = InputConstants.getKey(this.bindSetting.getValue(), 0);
            mc.options.keySmoothCamera.setKey(key);
        } else {
            mc.options.keySmoothCamera.setKey(null);
        }
    }

    @Override
    public void onEnable() {
        prevFov = mc.options.fov().get();


        mc.options.fov().set(30);
    }
    @Override
    public void onTick() {

    }
    @Override
    public void onDisable() {
        mc.options.fov().set(prevFov);
        mc.options.keySmoothCamera.setDown(false);
    }
}
