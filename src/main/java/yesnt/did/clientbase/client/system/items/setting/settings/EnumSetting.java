package yesnt.did.clientbase.client.system.items.setting.settings;

import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.client.system.items.setting.Setting;

import java.util.Arrays;
import java.util.List;

public class EnumSetting<T extends Enum<T>> extends Setting<Enum<T>> {
    private final List<T> options;
    private T value;
    private String displayValue;
    private int index;

    public EnumSetting(@NotNull String name, String description, T value) {
        super(name, description, value);
        this.value = value;
        this.displayValue = value.toString();
        this.options = Arrays.asList(value.getDeclaringClass().getEnumConstants());
        this.index = options.indexOf(value);
    }
    public EnumSetting(@NotNull String name, T value) {
        super(name, "", value);
        this.value = value;
        this.displayValue = value.toString();
        this.options = Arrays.asList(value.getDeclaringClass().getEnumConstants());
        this.index = options.indexOf(value);
    }

    public void cycleLeft() {
        if (index == 0) index = options.size() - 1;
        else index--;
        value = options.get(index);
        displayValue = value.toString();
    }
    public void cycleRight() {
        if (index == options.size() - 1) index = 0;
        else index++;
        value = options.get(index);
        displayValue = value.toString();
    }

    public void setIndex(int index) {
        if (index >= 0 && index < options.size()) {
            this.index = index;
            this.value = options.get(index);
            displayValue = value.toString();
        }
    }
    public int getIndex() {
        return index;
    }

    public String getDisplayValue() {
        //String value2Lower = displayValue.toLowerCase();
        String valueNoFirst = displayValue.substring(1).toLowerCase();
        String firstLetter = displayValue.substring(0,1);
        String first2Upper = firstLetter.toUpperCase();
        String newValue = first2Upper + valueNoFirst;

        return newValue;
    }
    public void setDisplayValue(String displayValue) {
        this.displayValue = displayValue;
    }

    @Override
    public T getValue() {
        return value;
    }

    public void setValue(String value) {
        for (T values : getOptions()) {
            if (value.equals(values.name())) {
                this.value = values;
                this.index = options.indexOf(values);
                setIndex(index);
            }
        }
        if (consumer != null) consumer.accept(runnable);
    }
    public List<T> getOptions() {
        return options;
    }
    public void addOption(T value) {
        options.add(value);
    }
    public void addOptionAt(T value, int index) {
        options.add(index, value);
    }
    public void clearOptions() {
        options.clear();
    }
    public void removeOption(int index) {
        options.remove(index);
    }
    public boolean isEmpty() {
        return options.isEmpty();
    }
    public int getListSize() {
        return options.size();
    }
    public boolean listContains(T value) {
        return options.contains(value);
    }
    public T getFirst() {
        return options.getFirst();
    }
    public T getLast() {
        return options.getLast();
    }
    public void setAtIndex(T value, int index) {
        options.set(index, value);
    }
    public T getAtIndex(int index) {
        return options.get(index);
    }
    public void addFirst(T value) {
        options.addFirst(value);
    }
    public void addLast(T value) {
        options.addLast(value);
    }
}
