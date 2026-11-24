package yesnt.did.clientbase.client.system.items.setting.settings;

import yesnt.did.clientbase.client.system.items.setting.Setting;

public class NullSetting extends Setting<String> {
    public NullSetting(String name, String description) {
        super(name, description, null);
    }
    public NullSetting(String name) {
        super(name, "", null);
    }
}
