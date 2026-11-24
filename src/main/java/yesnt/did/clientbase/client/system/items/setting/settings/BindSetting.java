package yesnt.did.clientbase.client.system.items.setting.settings;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import yesnt.did.clientbase.client.system.items.Item;
import yesnt.did.clientbase.client.system.items.setting.Setting;

import java.util.function.Consumer;

public class BindSetting extends Setting<Integer> {
    public enum Key {
        NONE(-2);

        final int key;
        Key(int key) {
            this.key = key;
        }
        public int getKey() {
            return key;
        }
    }

    public Item parent;
    public Consumer<Runnable> consumer;
    public Runnable runnable;
    public BindSetting(@NotNull String name, String description, int value) {
        super(name, description, value);
    }
    public BindSetting(@NotNull String name, String description, Key value) {
        super(name, description, value.getKey());
    }

    public void onKey(int key, int action) {
        if (key == this.getValue() && action == GLFW.GLFW_PRESS) {
            consumer.accept(runnable);
        }

    }

    public void setBindAction(Runnable run) {
        consumer = b -> run.run();
        runnable = run;
    }

}
