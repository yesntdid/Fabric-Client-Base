package yesnt.did.clientbase.client.system.items.setting.settings;

import yesnt.did.clientbase.client.system.items.setting.Setting;

import java.awt.*;

public class ColorSetting extends Setting<Integer> {
    private int numberValue;
    private Color colorValue;

    private int red;
    private int green;
    private int blue;
    private int alpha;

    private String displayValueRed;
    private String displayValueGreen;
    private String displayValueBlue;
    private String displayValueAlpha;

    private boolean extended;

    public ColorSetting(String name, String description, Color value) {
        super(name, description, value.getRGB());
        this.numberValue = value.getRGB();
        this.colorValue = value;
        this.red = value.getRed();
        this.green = value.getGreen();
        this.blue = value.getBlue();
        this.alpha = value.getAlpha();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);

        extended = false;
    }
    public ColorSetting(String name, Color value) {
        super(name, "", value.getRGB());
        this.numberValue = value.getRGB();
        this.colorValue = value;
        this.red = value.getRed();
        this.green = value.getGreen();
        this.blue = value.getBlue();
        this.alpha = value.getAlpha();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
    }
    public ColorSetting(String name, String description, int value) {
        super(name, description, value);
        numberValue = value;
        colorValue = new Color(value);
        this.red = colorValue.getRed();
        this.green = colorValue.getGreen();
        this.blue = colorValue.getBlue();
        this.alpha = colorValue.getAlpha();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
    }
    public ColorSetting(String name, int value) {
        super(name, "", value);
        numberValue = value;
        colorValue = new Color(value);
        this.red = colorValue.getRed();
        this.green = colorValue.getGreen();
        this.blue = colorValue.getBlue();
        this.alpha = colorValue.getAlpha();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
    }

    public int getNumberValue() {
        return numberValue;
    }
    public void setNumberValue(int numberValue) {
        this.numberValue = numberValue;
        this.colorValue = new Color(numberValue);
        this.red = colorValue.getRed();
        this.green = colorValue.getGreen();
        this.blue = colorValue.getBlue();
        this.alpha = colorValue.getAlpha();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
        change();
    }

    public Color getColorValue() {
        return colorValue;
    }
    public void setColorValue(Color colorValue) {
        this.colorValue = new Color(numberValue);
        this.numberValue = colorValue.getRGB();
        this.red = colorValue.getRed();
        this.green = colorValue.getGreen();
        this.blue = colorValue.getBlue();
        this.alpha = colorValue.getAlpha();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
        change();
    }

    public String getDisplayValueRed() {
        return displayValueRed;
    }
    public void setDisplayValueRed(String displayValueRed) {
        this.displayValueRed = displayValueRed;
    }
    public String getDisplayValueGreen() {
        return displayValueGreen;
    }
    public void setDisplayValueGreen(String displayValueGreen) {
        this.displayValueGreen = displayValueGreen;
    }
    public String getDisplayValueBlue() {
        return displayValueBlue;
    }
    public void setDisplayValueBlue(String displayValueBlue) {
        this.displayValueBlue = displayValueBlue;
    }
    public String getDisplayValueAlpha() {
        return displayValueAlpha;
    }
    public void setDisplayValueAlpha(String displayValueAlpha) {
        this.displayValueAlpha = displayValueAlpha;
    }

    public int getRed() {
        return red;
    }
    public void setRed(int red) {
        this.red = red;
        colorValue = new Color(red, green, blue, alpha);
        numberValue = colorValue.getRGB();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
        change();
    }

    public int getGreen() {
        return green;
    }
    public void setGreen(int green) {
        this.green = green;
        colorValue = new Color(red, green, blue, alpha);
        numberValue = colorValue.getRGB();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
        change();
    }

    public int getBlue() {
        return blue;
    }
    public void setBlue(int blue) {
        this.blue = blue;
        colorValue = new Color(red, green, blue, alpha);
        numberValue = colorValue.getRGB();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
        change();
    }

    public int getAlpha() {
        return alpha;
    }
    public void setAlpha(int alpha) {
        this.alpha = alpha;
        colorValue = new Color(red, green, blue, alpha);
        numberValue = colorValue.getRGB();

        displayValueRed = String.valueOf(red);
        displayValueGreen = String.valueOf(green);
        displayValueBlue = String.valueOf(blue);
        displayValueAlpha = String.valueOf(alpha);
        change();
    }

    public boolean isExtended() {
        return extended;
    }
    public void setExtended(boolean extended) {
        this.extended = extended;
    }
    public void toggleExtend() {
        extended = !extended;
    }

    public void change() {
        if (consumer != null) consumer.accept(runnable);
    }
}