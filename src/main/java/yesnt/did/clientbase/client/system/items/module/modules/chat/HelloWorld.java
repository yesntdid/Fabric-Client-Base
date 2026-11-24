package yesnt.did.clientbase.client.system.items.module.modules.chat;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;

public class HelloWorld extends ToggleableModule {
    public HelloWorld() {
        super("HelloWorld", "Says \"Hello World!\" in chat.", ModuleCategory.CHAT);
    }

    @Override
    public void onEnable() {
        sendChat("Hello World!");
    }
}
