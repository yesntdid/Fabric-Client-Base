package yesnt.did.clientbase.client.system.items.module.modules.movement;

import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;

public class ElytraFly extends ToggleableModule {
    enum modes {Old}

    EnumSetting<modes> mode = new EnumSetting<>("Mode", "Mode for EFly.", modes.Old);
    NumberSetting<Double> speed = new NumberSetting<>("Speed", "Speed of flight.", 0.2, 0.01, 1d);

    public ElytraFly() {
        super("ElytraFly", "Makes flying with an elytra a lot better.", ModuleCategory.MOVEMENT);

        this.bindSetting.setValue(GLFW.GLFW_KEY_BACKSLASH);

        registerSettings(mode, speed);
    }

    @Override
    public void onTick() {
        velocityFly();
    }

    public void velocityFly() {
        if (mc.player == null) return;
        if (mc.player.inventoryMenu.getSlot(6).getItem().getItem() != Items.ELYTRA ||
                !mc.player.isFallFlying()
        ) return;

        mc.player.setDeltaMovement(0, 0, 0);

        float yawRadians = (float) Math.toRadians(mc.player.yHeadRot);
        float sinYaw = (float) Math.sin(yawRadians);
        float cosYaw = (float) Math.cos(yawRadians);

        Vec3 forward = new Vec3(sinYaw, 0, -cosYaw);
        Vec3 right = new Vec3(cosYaw, 0, sinYaw);
        Vec3 playerVelocity = mc.player.getDeltaMovement();

        if (mc.options.keyJump.isDown())
            playerVelocity = playerVelocity.add(0, speed.getValue() * 5f, 0);
        if (mc.options.keyShift.isDown())
            playerVelocity = playerVelocity.subtract(0, speed.getValue() * 5f, 0);

        if (mc.options.keyRight.isDown())
            playerVelocity = playerVelocity.add(right.scale(-speed.getValue() * 5f));
        if (mc.options.keyLeft.isDown())
            playerVelocity = playerVelocity.add(right.scale(speed.getValue() * 5f));
        if (mc.options.keyDown.isDown())
            playerVelocity = playerVelocity.add(forward.scale(speed.getValue() * 5f));
        if (mc.options.keyUp.isDown())
            playerVelocity = playerVelocity.add(forward.scale(-speed.getValue() * 5f));

        mc.player.setDeltaMovement(playerVelocity);
    }
}
