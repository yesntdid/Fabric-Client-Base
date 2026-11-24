package yesnt.did.clientbase.core.util.utils;

import yesnt.did.clientbase.core.util.Util;

import java.util.Arrays;
import java.util.List;

public class EnumUtils<T extends Enum<T>> extends Util {
    private final List<T> options;
    private T value;
    private int index;

    public EnumUtils(T value) {
        this.value = value;
        this.options = Arrays.asList(value.getDeclaringClass().getEnumConstants());
        this.index = options.indexOf(value);
    }

    public void cycleLeft() {
        if (index == 0) index = options.size() - 1;
        else index--;
        value = options.get(index);
    }
    public void cycleRight() {
        if (index == options.size() - 1) index = 0;
        else index++;
        value = options.get(index);
    }

    public void setIndex(int index) {
        if (index >= 0 && index < options.size()) {
            this.index = index;
            this.value = options.get(index);
        }
    }
    public int getIndex() {
        return index;
    }

    public T getValue() {
        return value;
    }
    public void setValue(T value) {
        for (T values : getOptions()) {
            if (value.equals(values)) {
                this.value = values;
                this.index = options.indexOf(values);
                setIndex(index);
            }
        }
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
