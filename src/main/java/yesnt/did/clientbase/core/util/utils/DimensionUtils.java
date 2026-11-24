package yesnt.did.clientbase.core.util.utils;

import yesnt.did.clientbase.core.util.Util;

public class DimensionUtils extends Util {
    public DimensionUtils() {
    }

    public static String getCurrentDimension() {
        assert mc.level != null;

        boolean overworld = mc.level.dimensionType().fixedTime().isEmpty() &&
                mc.level.dimensionType().hasSkyLight() &&
                !mc.level.dimensionType().hasCeiling() &&
                !mc.level.dimensionType().ultraWarm() &&
                mc.level.dimensionType().natural() &&
                mc.level.dimensionType().coordinateScale() == 1.0 &&
                mc.level.dimensionType().bedWorks() &&
                !mc.level.dimensionType().respawnAnchorWorks() &&
                mc.level.dimensionType().minY() == -64 &&
                mc.level.dimensionType().height() == 384 &&
                mc.level.dimensionType().logicalHeight() == 384 &&
                mc.level.dimensionType().infiniburn().getName().getString().equals("#minecraft:infiniburn_overworld") &&
                mc.level.dimensionType().effectsLocation().toString().equals("minecraft:overworld") &&
                mc.level.dimensionType().ambientLight() == 0.0 &&
                !mc.level.dimensionType().monsterSettings().piglinSafe() &&
                mc.level.dimensionType().monsterSettings().hasRaids() &&
                mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMinValue() == 0 &&
                mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMaxValue() == 7 &&
                mc.level.dimensionType().monsterSettings().monsterSpawnBlockLightLimit() == 0;
        boolean nether = mc.level.dimensionType().fixedTime().isPresent() &&
                mc.level.dimensionType().fixedTime().getAsLong() == 18000 &&
                !mc.level.dimensionType().hasSkyLight() &&
                mc.level.dimensionType().hasCeiling() &&
                mc.level.dimensionType().ultraWarm() &&
                !mc.level.dimensionType().natural() &&
                mc.level.dimensionType().coordinateScale() == 8.0 &&
                !mc.level.dimensionType().bedWorks() &&
                mc.level.dimensionType().respawnAnchorWorks() &&
                mc.level.dimensionType().minY() == 0 &&
                mc.level.dimensionType().height() == 256 &&
                mc.level.dimensionType().logicalHeight() == 128 &&
                mc.level.dimensionType().infiniburn().getName().getString().equals("#minecraft:infiniburn_nether") &&
                mc.level.dimensionType().effectsLocation().toString().equals("minecraft:the_nether") &&
                mc.level.dimensionType().ambientLight() == 0.1 &&
                mc.level.dimensionType().monsterSettings().piglinSafe() &&
                !mc.level.dimensionType().monsterSettings().hasRaids() &&
                mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMinValue() == 7 &&
                mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMaxValue() == 7 &&
                mc.level.dimensionType().monsterSettings().monsterSpawnBlockLightLimit() == 15;
        boolean end = mc.level.dimensionType().fixedTime().isPresent() &&
                mc.level.dimensionType().fixedTime().getAsLong() == 6000 &&
                !mc.level.dimensionType().hasSkyLight() &&
                !mc.level.dimensionType().hasCeiling() &&
                !mc.level.dimensionType().ultraWarm() &&
                !mc.level.dimensionType().natural() &&
                mc.level.dimensionType().coordinateScale() == 1.0 &&
                !mc.level.dimensionType().bedWorks() &&
                !mc.level.dimensionType().respawnAnchorWorks() &&
                mc.level.dimensionType().minY() == 0 &&
                mc.level.dimensionType().height() == 256 &&
                mc.level.dimensionType().logicalHeight() == 256 &&
                mc.level.dimensionType().infiniburn().getName().getString().equals("#minecraft:infiniburn_end") &&
                mc.level.dimensionType().effectsLocation().toString().equals("minecraft:the_end") &&
                mc.level.dimensionType().ambientLight() == 0.0 &&
                !mc.level.dimensionType().monsterSettings().piglinSafe() &&
                mc.level.dimensionType().monsterSettings().hasRaids() &&
                mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMinValue() == 0 &&
                mc.level.dimensionType().monsterSettings().monsterSpawnLightTest().getMaxValue() == 7 &&
                mc.level.dimensionType().monsterSettings().monsterSpawnBlockLightLimit() == 0;
        boolean custom = !overworld && !nether && !end;

        if (overworld) {
            return "overworld";
        }  else if (nether) {
            return "nether";
        }  else if (end) {
            return "end";
        } else if (custom) {
            return "custom";
        }

        //System.out.println(overworld + " " + nether + " " + end + " " + custom);

        return "none";
    }
}
