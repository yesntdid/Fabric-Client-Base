package yesnt.did.clientbase.client.system.items.module.modules.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.core.util.utils.RenderBoxUtils;

public class Tracers extends ToggleableModule implements RenderBoxUtils {

    public Tracers() {
        super("Tracers", "Draws a line to certain things.", ModuleCategory.RENDER);

    }


    @Override
    public void render(WorldRenderContext context) {

    }
}
