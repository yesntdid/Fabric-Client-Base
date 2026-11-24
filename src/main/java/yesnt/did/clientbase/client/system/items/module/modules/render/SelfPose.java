package yesnt.did.clientbase.client.system.items.module.modules.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.ColorSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;
import yesnt.did.clientbase.core.util.utils.RenderBoxUtils;

import java.awt.*;

public class SelfPose extends ToggleableModule implements RenderBoxUtils {
    private final BooleanSetting cull = new BooleanSetting("Cull", "Should it cull box faces.", true);
    private final ColorSetting color = new ColorSetting("Color", "Color of the box.", Color.red);
    private final NumberSetting<Float> red = new NumberSetting<>("Red", "Changes the red value of the box", 1f, 0f, 1f);
    private final NumberSetting<Float> green = new NumberSetting<>("Green", "Changes the green value of the box", 0f, 0f, 1f);
    private final NumberSetting<Float> blue = new NumberSetting<>("Blue", "Changes the blue value of the box", 0f, 0f, 1f);
    private final NumberSetting<Float> alpha = new NumberSetting<>("Alpha", "Changes the alpha value of the box", 0.5f, 0f, 1f);
    private final BooleanSetting atFeet = new BooleanSetting("AtFeet", "Puts the box at your feet.", false);
    private final NumberSetting<Double> size = new NumberSetting<>("Size", "Changes the box size.", 1d, 1d, 10d);

    BooleanSetting enBlend = new BooleanSetting("EnBland", false);
    BooleanSetting enDepthT = new BooleanSetting("EnDepthT", false);
    BooleanSetting dMask = new BooleanSetting("DepthMask", false);

    public SelfPose() {
        super("SelfPose", "Renders a box at your feet.", ModuleCategory.RENDER);

        this.bindSetting.setValue(GLFW.GLFW_KEY_R);
        alpha.setIncrement(0.01);

        registerSettings(
                enBlend,
                enDepthT,
                dMask,
                red,
                green,
                blue,
                alpha,
                cull,
                atFeet,
                size
        );
    }


    @Override
    public void render(WorldRenderContext context) {
        if (enabled()) return;
        filledBox(context,
                enBlend.getValue(),
                enDepthT.getValue(),
                dMask.getValue(),
                red.getValue(),
                green.getValue(),
                blue.getValue(),
                alpha.getValue(),
                size.getValue(),
                atFeet.getValue(),
                cull.getValue());
    }
}