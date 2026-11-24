package yesnt.did.clientbase.client.system.items.setting.settings;

import org.jetbrains.annotations.NotNull;
import yesnt.did.clientbase.client.system.items.setting.Setting;

public class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(@NotNull String name, String description, boolean value) {
        super(name, description, value);
    }
    public BooleanSetting(@NotNull String name, boolean value) {
        super(name, "", value);
    }

    public void toggleValue() {
        this.setValue(!getValue());
        if (consumer != null) consumer.accept(runnable);
    }
}
