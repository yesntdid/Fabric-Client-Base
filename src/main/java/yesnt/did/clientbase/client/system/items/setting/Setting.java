package yesnt.did.clientbase.client.system.items.setting;

import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.client.system.items.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Setting<T> extends Item {
    public Item parent;
    public List<Setting<?>> subSettings = new ArrayList<>();

    private T value;
    private String displayValue;

    private Consumer<T> consumert;

    public Consumer<Runnable> consumer;
    public Runnable runnable;

    public Setting(@NotNull String name, String description, T value) {
        this.name = name;
        this.displayname = name;
        this.description = description;
        this.value = value;
    }

    public List<Setting<?>> getSubSettings() {
        return subSettings;
    }
    public void registerSubSetting(Setting<?> subSetting) {
        this.subSettings.add(subSetting);
        subSetting.parent = this;
    }
    public void registerSubSettings(Setting<?>... subSettings) {
        for (Setting<?> subSetting : subSettings) {
            registerSubSetting(subSetting);
        }
    }

    public Item getParent() {
        return parent;
    }
    public void setParent(Item parent) {
        this.parent = parent;
    }

    public void setDisplayValue(String displayValue) {
        this.displayValue = displayValue;
    }
    public String getDisplayValue() {
        return displayValue;
    }
    public void setValue(T value) {
        if (!this.value.equals(value)) {
            this.value = value;
            displayValue = value.toString();
            if (consumer != null) consumer.accept(runnable);
        }
    }
    public T getValue() {
        return value;
    }

    public void onChange(Runnable run) {
        consumer = b -> run.run();
        runnable = run;
    }

    public void onChange(Consumer<T> consumer) {
        this.consumert = consumer;

    }

    public Consumer<T> getConsumert() {
        return this.consumert;
    }

}
