package yesnt.did.clientbase.client.system.items.module.modules.chat;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;

public class DimensionLogger extends ToggleableModule {
    public DimensionLogger() {
        super("DimensionLogger", "Logs what dimension you're in.", ModuleCategory.CHAT);
    }

    @Override
    public void onTick() {
        if (mc.level == null || mc.player == null) return;
        System.out.println(mc.level.dimensionType());
        System.out.println(mc.screen);
        System.out.println(mc.player.getAbilities().invulnerable);

        System.out.println();

        System.out.println(mc.level.dimensionType().infiniburn().getName());
        System.out.println(mc.level.dimensionType().effectsLocation());
        System.out.println(mc.level.dimensionType().monsterSettings().monsterSpawnLightTest());
        System.out.println(mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMinValue());
        System.out.println(mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMaxValue());

        System.out.println();

        System.out.println(mc.level.dimensionType().infiniburn().getName().getString().equals("#minecraft:infiniburn_end"));
        System.out.println(mc.level.dimensionType().effectsLocation().toString().equals("minecraft:the_end"));
        System.out.println(mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMinValue() == 0);
        System.out.println(mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMaxValue() == 7);
    }
}
