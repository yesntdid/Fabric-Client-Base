package yesnt.did.clientbase.client.system.items.setting.settings;

import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.client.system.items.setting.Setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringSetting extends Setting<String> {
    private List<String> values;
    private int index;

    public StringSetting(@NotNull String name, String description, List<String> values) {
        super(name, description, values.getFirst());

        this.values = new ArrayList<>();
        this.values.addAll(values);
        index = 0;
    }
    public StringSetting(@NotNull String name, List<String> values) {
        super(name, "", values.getFirst());

        this.values = new ArrayList<>();
        this.values.addAll(values);
        index = 0;
    }
    public StringSetting(@NotNull String name, String description, String value) {
        super(name, description, value);

        this.values = new ArrayList<>();
        this.values.add(value);
        index = 0;
    }

    public StringSetting(@NotNull String name, String value) {
        super(name, "", value);

        this.values = new ArrayList<>();
        this.values.add(value);
        index = 0;
    }

    public List<String> getValues() {
        return values;
    }
    public void setValues(String[]... values) {
        this.values.clear();
        for (String[] value : values) {
            this.values.add(Arrays.toString(value));
        }
        if (consumer != null) consumer.accept(runnable);
    }
    public int getIndex() {
        return index;
    }
    public void setIndex(int index) {
        this.index = index;
    }
    public void addValue(String value) {
        values.add(value);
    }
    public void addValueAt(String value, int index) {
        values.add(index, value);
    }
    public void clearValues() {
        values.clear();
    }
    public void removeValue(int index) {
        values.remove(index);
    }
    public boolean isEmpty() {
        return values.isEmpty();
    }
    public int getListSize() {
        return values.size();
    }
    public boolean listContains(String value) {
        return values.contains(value);
    }
    public String getFirst() {
        return values.getFirst();
    }
    public String getLast() {
        return values.getLast();
    }
    public void setAtIndex(String value, int index) {
        values.set(index, value);
    }
    public String getAtIndex(int index) {
        return values.get(index);
    }
    public void addFirst(String value) {
        values.addFirst(value);
    }
    public void addLast(String value) {
        values.addLast(value);
    }
}
