package yesnt.did.clientbase.client.system.items.module.modules.render;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.EnumSetting;

public class FullBright extends ToggleableModule {
    enum modes {Gamma, Potion}

    EnumSetting<modes> mode = new EnumSetting<>("Mode", "FullBright ePortalMode.", modes.Potion);

    private double lastGamma;

    public FullBright() {
        super("FullBright", "Brightens up your life.", ModuleCategory.RENDER);

        registerSettings(mode);
    }

    @Override
    public void onEnable() {
        this.lastGamma = mc.options.gamma().get();
    }

    @Override
    public void onDisable() {
        if (mc.player == null) return;

        if (mode.getValue().equals(modes.Gamma)) {
            mc.options.gamma().set(lastGamma);
        }

        if (mode.getValue().equals(modes.Potion)) {
            Holder<MobEffect> nightVisionEffectHolder = MobEffects.NIGHT_VISION;
            mc.player.removeEffect(nightVisionEffectHolder);
        }
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;

        switch (mode.getValue()) {
            case Gamma -> {gamma();}
            case Potion -> {nightVision();}
        }
    }

    public void gamma() {
        assert mc.player != null;

        mc.options.gamma().set(100.0);
    }

    public void nightVision() {
        assert mc.player != null;

        Holder<MobEffect> nightVisionEffectHolder = MobEffects.NIGHT_VISION;
        int duration = 6000;
        int amplifier = 1;
        MobEffectInstance effectInstance = new MobEffectInstance(nightVisionEffectHolder,duration,amplifier);
        mc.player.addEffect(effectInstance);
    }
}
