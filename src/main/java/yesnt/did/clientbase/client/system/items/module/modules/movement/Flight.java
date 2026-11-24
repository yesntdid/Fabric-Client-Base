package yesnt.did.clientbase.client.system.items.module.modules.movement;

import net.minecraft.world.phys.Vec3;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NumberSetting;

public class Flight extends ToggleableModule {
    enum modes {vanilla, velocity, pose}

    EnumSetting<modes> mode = new EnumSetting<>("Mode", "Flight ePortalMode.", modes.vanilla);
    NumberSetting<Double> speed = new NumberSetting<>("Speed", "Speed of flight.", 0.2, 0.01, 1d);
    BooleanSetting verticalSpeedMatch = new BooleanSetting("VerticalSpeedMatch", "Matches your vertical speed to your horizontal speed, otherwise uses vanilla ratio.", false);
    BooleanSetting noSneak = new BooleanSetting("NoSneak", "Prevents you from sneaking while flying.", false);

    public Flight() {
        super("Flight", "Makes you fly.", ModuleCategory.MOVEMENT);

        registerSettings(
                mode,
                speed,
                verticalSpeedMatch,
                noSneak
        );
    }

    @Override
    public void onDisable() {
        vFlyOff();
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;


        modes modeValue = mode.getValue();
        switch (modeValue) {
            case vanilla -> {
                vanillaFly();
            }
            case velocity -> {
                velocityFly();
            }
            case pose -> {
                poseFly();
            }
            case null, default -> {}
        }
    }

    public void vanillaFly() {
        assert mc.player != null;
        mc.player.getAbilities().mayfly = true;
    }
    public void vFlyOff() {
        assert mc.player != null;

        if (mc.player.getAbilities().invulnerable) return;

        mc.player.getAbilities().mayfly = false;
        if (mc.player.getAbilities().flying) {
            mc.player.getAbilities().flying = false;
        }
    }

    public void velocityFly() {
        assert mc.player != null;
        vFlyOff();

        mc.player.setDeltaMovement(0, 0, 0);

        float yawRadians = (float) Math.toRadians(mc.player.yHeadRot);
        float sinYaw = (float) Math.sin(yawRadians);
        float cosYaw = (float) Math.cos(yawRadians);

        Vec3 forward = new Vec3(sinYaw, 0, -cosYaw);
        Vec3 right = new Vec3(cosYaw, 0, sinYaw);
        Vec3 playerVelocity = mc.player.getDeltaMovement();

        if (mc.options.keyJump.isDown())
            playerVelocity = playerVelocity.add(0, speed.getValue() * (verticalSpeedMatch.getValue() ? 10f : 5f), 0);
        if (mc.options.keyShift.isDown())
            playerVelocity = playerVelocity.subtract(0, speed.getValue() * (verticalSpeedMatch.getValue() ? 10f : 5f), 0);

        if (mc.options.keyRight.isDown())
            playerVelocity = playerVelocity.add(right.scale(-speed.getValue() * (verticalSpeedMatch.getValue() ? 10f : 5f)));
        if (mc.options.keyLeft.isDown())
            playerVelocity = playerVelocity.add(right.scale(speed.getValue() * (verticalSpeedMatch.getValue() ? 10f : 5f)));
        if (mc.options.keyDown.isDown())
            playerVelocity = playerVelocity.add(forward.scale(speed.getValue() * (verticalSpeedMatch.getValue() ? 10f : 5f)));
        if (mc.options.keyUp.isDown())
            playerVelocity = playerVelocity.add(forward.scale(-speed.getValue() * (verticalSpeedMatch.getValue() ? 10f : 5f)));

        mc.player.setDeltaMovement(playerVelocity);

        if (noSneak.getValue()) {
            mc.player.setOnGround(false);
        }
    }

    public void poseFly() {
        assert mc.player != null;
        vFlyOff();

        double x = mc.player.getX();
        double y = mc.player.getY();
        double z = mc.player.getZ();

        if (mc.options.keyJump.isDown()) {
            mc.player.setPos(x,y+1,z);
        }
        if (mc.options.keyLeft.isDown()) {
            mc.player.setPos(x+1,y,z);
        }
        if (mc.options.keyRight.isDown()) {
            mc.player.setPos(x,y,z+1);
        }
    }
}
