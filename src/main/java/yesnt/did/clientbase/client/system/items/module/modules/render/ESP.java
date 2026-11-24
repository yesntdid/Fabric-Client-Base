package yesnt.did.clientbase.client.system.items.module.modules.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.ColorSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NullSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;
import yesnt.did.clientbase.core.util.utils.RenderBoxUtils;

import java.awt.*;

public class ESP extends ToggleableModule implements RenderBoxUtils {
    private final ColorSetting color = new ColorSetting("Color", "Color of the box.", Color.red);
    private final NumberSetting<Float> red = new NumberSetting<>("Red", "Changes the red value of the box", 1f, 0f, 1f);
    private final NumberSetting<Float> green = new NumberSetting<>("Green", "Changes the green value of the box", 0f, 0f, 1f);
    private final NumberSetting<Float> blue = new NumberSetting<>("Blue", "Changes the blue value of the box", 0f, 0f, 1f);
    private final NumberSetting<Float> alpha = new NumberSetting<>("Alpha", "Changes the alpha value of the box", 0.5f, 0f, 1f);
    private final NullSetting targets = new NullSetting("Targets", "What entities to render a box for.");
    private final BooleanSetting players = new BooleanSetting("Players", "Show box around players.", true);
    private final BooleanSetting mobs = new BooleanSetting("Mobs", "Show box around mobs.", true);
    private final BooleanSetting items = new BooleanSetting("Items", "Show box around items.", false);
    private final BooleanSetting crystals = new BooleanSetting("Crystals", "Show box around crystals.", false);
    private final BooleanSetting itemFrames = new BooleanSetting("ItemFrames", "Show box around item frames.", false);

    public ESP() {
        super("ESP", "Shows a box around entities.", ModuleCategory.RENDER);

        targets.registerSubSettings(
                players,
                mobs,
                items,
                crystals,
                itemFrames
        );

        registerSettings(
                red,
                green,
                blue,
                alpha,
                targets
        );
    }

    @Override
    public void render(WorldRenderContext context) {
        assert mc.player != null;
        assert mc.level != null;

        if (!this.enabled()) return;

        for (Entity entity : mc.level.getEntities().getAll()) {

            if (entity instanceof Player && players.getValue()) {
                if (entity == mc.player) continue;
                AABB box = entity.getBoundingBox();
                filledBox(context,
                        box,
                        red.getValue(),
                        green.getValue(),
                        blue.getValue(),
                        alpha.getValue(),
                        false,
                        true);
            }
            if (entity instanceof Mob && mobs.getValue()) {
                AABB box = entity.getBoundingBox();
                filledBox(context,
                        box,
                        red.getValue(),
                        green.getValue(),
                        blue.getValue(),
                        alpha.getValue(),
                        false,
                        true);
            }
            if (entity instanceof ItemEntity && items.getValue()) {
                AABB box = entity.getBoundingBox();
                filledBox(context,
                        box,
                        red.getValue(),
                        green.getValue(),
                        blue.getValue(),
                        alpha.getValue(),
                        false,
                        true);
            }
            if (entity instanceof EndCrystal && crystals.getValue()) {
                AABB box = entity.getBoundingBox();
                filledBox(context,
                        box,
                        red.getValue(),
                        green.getValue(),
                        blue.getValue(),
                        alpha.getValue(),
                        false,
                        true);
            }
            if (entity instanceof ItemFrame && itemFrames.getValue()) {
                AABB box = entity.getBoundingBox();
                filledBox(context,
                        box,
                        red.getValue(),
                        green.getValue(),
                        blue.getValue(),
                        alpha.getValue(),
                        false,
                        true);
            }
        }
    }
}
