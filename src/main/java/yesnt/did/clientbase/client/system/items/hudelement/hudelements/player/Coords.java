package yesnt.did.clientbase.client.system.items.hudelement.hudelements.player;

import yesnt.did.clientbase.client.system.items.hudelement.TextHudElement;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.ColorSetting;
import yesnt.did.clientbase.core.util.utils.DimensionUtils;

import java.awt.*;
import java.text.DecimalFormat;

public class Coords extends TextHudElement {
    private final BooleanSetting netherCoords = new BooleanSetting("NetherCoords", "Displays your nether coords after overworld coords.", false);
    private final ColorSetting textColor = new ColorSetting("TextColor", "Sets the coordinates text color.", Color.white);

    private final DecimalFormat displayFormat = new DecimalFormat("0.00");

    public Coords() {
        super("Coordinates", "Displays your coordinates.", HudCategory.PLAYER);

        registerSettings(
                netherCoords,
                textColor
        );
    }

    @Override
    public void onTick() {
        this.setText(theText());
        setTextColor(textColor.getColorValue());
    }

    public String theText() {
        if (mc.player == null || mc.level == null) return " ";

        double poseX = mc.player.getX();
        double poseY = mc.player.getY();
        double poseZ = mc.player.getZ();

        String stringX = displayFormat.format(poseX);
        String stringY = displayFormat.format(poseY);
        String stringZ = displayFormat.format(poseZ);

        String coordsString = String.format("X: %s, Y: %s, Z: %s", stringX, stringY, stringZ);

        String dimension = DimensionUtils.getCurrentDimension();
        //System.out.println(dimension);

        if ((dimension.equals("overworld") || dimension.equals("nether")) && netherCoords.getValue()) {

            double poseXN = mc.player.getX();
            double poseYN = mc.player.getY();
            double poseZN = mc.player.getZ();

            if (dimension.equals("overworld")) {
                poseXN /= 8;
                poseYN /= 8;
                poseZN /= 8;
            } else {
                poseXN *= 8;
                poseYN *= 8;
                poseZN *= 8;
            }

            String stringXN = displayFormat.format(poseXN);
            String stringYN = displayFormat.format(poseYN);
            String stringZN = displayFormat.format(poseZN);

            String netherString = String.format(" (X: %s, Y: %s, Z: %s)", stringXN, stringYN, stringZN);

            coordsString += netherString;
        }

        return coordsString;
    }
}
