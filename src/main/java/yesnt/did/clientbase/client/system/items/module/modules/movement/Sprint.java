package yesnt.did.clientbase.client.system.items.module.modules.movement;

import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;

import java.util.Objects;

public class Sprint extends ToggleableModule {
    enum modes {Strict, Rage}

    EnumSetting<modes> mode = new EnumSetting<>("Mode", "Sprint ePortalMode.", modes.Strict);

    public Sprint() {
        super("Sprint", "Makes you sprint.", ModuleCategory.MOVEMENT);

        registerSettings(mode);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;

        if (mode.getValue().equals(modes.Strict)) {
            if (mc.options.keyUp.isDown() && !mc.options.keyDown.isDown()) {
                mc.player.setSprinting(true);
            }
        }
        if (mode.getValue().equals(modes.Rage)) {
            if (mc.options.keyUp.isDown() || mc.options.keyDown.isDown() || mc.options.keyLeft.isDown() || mc.options.keyRight.isDown()) {
                Objects.requireNonNull(mc.getConnection()).send(new ServerboundPlayerCommandPacket(mc.player, ServerboundPlayerCommandPacket.Action.START_SPRINTING));
                mc.player.setSprinting(true);
            }
        }

    }
}
