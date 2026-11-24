package yesnt.did.clientbase.client.system.items.module.modules.movement;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.utils.IPlayerContext;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BindSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.BindSetting.Key;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;

public class AutoWalk extends ToggleableModule {
    enum modes {Baritone, Basic}
    EnumSetting<modes> mode = new EnumSetting<>("Mode", "Automatic walking mode.", modes.Basic);
    BindSetting pauseBind = new BindSetting("PauseBind", "Key bind for pausing auto walk.", Key.NONE);
    IBaritone primeBaritone = BaritoneAPI.getProvider().getPrimaryBaritone();

    public AutoWalk() {
        super("AutoWalk", "Walks for you.", ModuleCategory.MOVEMENT);

        pauseBind.setBindAction(this::checkActivity);
        mode.onChange(this::e);

        registerSettings(
                mode,
                pauseBind
        );
    }

    public void e() {
        System.out.println("Should be changomg.");
        pauseBind.hiddenGui = !pauseBind.hiddenGui;
    }

    public void setGoalDist(Double distance) {
        IPlayerContext ctx = primeBaritone.getPlayerContext();

        GoalXZ goal = GoalXZ.fromDirection(
                ctx.playerFeetAsVec(),
                ctx.player().getYHeadRot(),
                distance
        );

        primeBaritone.getCustomGoalProcess().setGoal(goal);
    }
    public void checkActivity() {
        if (!this.enabled() || !mode.getValue().equals(modes.Baritone)) return;

        if (!isPaused()) pauseBaritone();
        else resumeBaritone();
    }
    public void pauseBaritone() {
        primeBaritone.getCommandManager().execute("pause");
    }
    public void resumeBaritone() {
        primeBaritone.getCommandManager().execute("resume");
    }
    public boolean isPaused() {
        return primeBaritone.getPathingBehavior().getGoal() != null &&
                !primeBaritone.getPathingBehavior().isPathing();
    }

    @Override
    public void onEnable() {
        if (isPaused()) resumeBaritone();

        if (mode.getValue().equals(modes.Baritone)) {
            setGoalDist(60_000_000.0);
            primeBaritone.getCustomGoalProcess().path();
        } else {
            mc.options.keyUp.setDown(true);
        }
        mc.options.keyUp.setDown(true);

    }
    @Override
    public void onDisable() {
        primeBaritone.getPathingBehavior().cancelEverything();
        mc.options.keyUp.setDown(false);
    }

}
