package yesnt.did.clientbase.client.system.items.module.modules.chat;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.*;

import java.awt.*;

public class TestModule extends ToggleableModule {
    enum values {Zero, One, Two, Three}

    private final NullSetting nullSetting = new NullSetting("TestNull", "Test NullSetting.");
    private final BooleanSetting booleanSetting = new BooleanSetting("TestBool", "Test BooleanSetting.", true);
    private final EnumSetting<values> enumSetting = new EnumSetting<>("TestEnum", "Test EnumSetting", values.Zero);
    private final ColorSetting colorSetting = new ColorSetting("TestColor", "Test ColorSetting.", Color.black);
    private final NumberSetting<Integer> numberSetting = new NumberSetting<>("NumSet", "Test NumberSetting.", 1, 0, 100);
    private final StringSetting stringSetting = new StringSetting("TestString", "Test StringSetting", "Hello World.");

    public TestModule() {
        super("TestModule", "Says hello and goodbye.", ModuleCategory.CHAT);

        registerSettings(
                nullSetting,
                booleanSetting,
                enumSetting,
                colorSetting,
                numberSetting,
                stringSetting
        );
    }

    @Override
    public void onTick() {
        values val = enumSetting.getValue();

        switch (val) {
            case Zero -> {sendChat("0");}
            case One -> {sendChat("1");}
            case Two -> {sendChat("2");}
            case Three -> {sendChat("3");}
        }
    }

    @Override
    public void onEnable() {
        sendChat("Hello World!");
    }

    @Override
    public void onDisable() {
        sendChat("Goodbye World!");
    }

    
}
