package yesnt.did.clientbase.client.system.items.setting.settings;

import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.core.util.utils.MathUtils;

import java.text.DecimalFormat;

public class NumberSetting<T extends Number> extends Setting<T> {
    private Number value, minimum, maximum;
    private boolean clampMin, clampMax;

    private T type;

    private final DecimalFormat displayFormat = new DecimalFormat("0.#####");

    private boolean incrementing = false;
    private double incrementStep = 1;

    String displayValue;

    public NumberSetting(@NotNull String name, String description, T value, T minimum, T maximum) {
        super(name, description, value);
        this.type = value;
        this.value = value;
        this.minimum = minimum;
        this.maximum = maximum;

        displayValue = displayFormat.format(value);
    }
    public NumberSetting(@NotNull String name, T value, T minimum, T maximum) {
        super(name, "", value);
        this.value = value;
        this.minimum = minimum;
        this.maximum = maximum;

        displayValue = displayFormat.format(value);
    }

    public void setValue(double value) {
        setValue(value, false, false);
    }
    public void setValue(Number value, boolean clamp, boolean round) {
        if (clamp) {
            if (clampMin && value.doubleValue() < minimum.doubleValue()) {
                value = minimum.doubleValue();
            }
            if (clampMax && value.doubleValue() > maximum.doubleValue()) {
                value = maximum.doubleValue();
            }
        }

        if(round && incrementing) {
            value = MathUtils.round(value.doubleValue(), incrementStep);
        }

        if (type instanceof Double) {
            this.value = value.doubleValue();
        } else if (type instanceof Float) {
            this.value = value.floatValue();
        } else if (type instanceof Long) {
            this.value = value.longValue();
        } else if (type instanceof Integer) {
            this.value = value.intValue();
        } else if (type instanceof Short) {
            this.value = value.shortValue();
        } else if (type instanceof Byte) {
            this.value = value.byteValue();
        }

        displayValue = displayFormat.format(this.value);
        if (consumer != null) consumer.accept(runnable);
    }

    public void clampMin() {
        clampMin = true;
    }
    public void clampMax() {
        clampMax = true;
    }
    public String getDisplayValue() {
        return displayValue;
    }
    public void setDisplayValue(String displayValue) {
        this.displayValue = displayValue;
    }
    public T getValue() {
        return (T) value;
    }

    public T getMinimum() {
        return (T) minimum;
    }

    public T getMaximum() {
        return (T) maximum;
    }

    public void incrementStep(double incrementStep) {
        this.incrementing = true;
        this.incrementStep = incrementStep;
    }
    public void increment(boolean positive) {
        if (positive) setValue(getValue().doubleValue() + getIncrement());
        else setValue(getValue().doubleValue() - getIncrement());
    }
    public double getIncrement() {
        return incrementStep;
    }
    public void setIncrement(double increment) {
        this.incrementStep = increment;
    }
}
