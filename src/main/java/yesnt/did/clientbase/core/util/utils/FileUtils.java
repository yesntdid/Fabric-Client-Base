package yesnt.did.clientbase.core.util.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import yesnt.did.clientbase.client.gui.guis.clickgui.element.ModuleCategoryElement;
import yesnt.did.clientbase.client.gui.guis.clickgui.element.ModuleElement;
import yesnt.did.clientbase.client.gui.screens.BaseGUI;
import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.module.modules.client.BaseClient;
import yesnt.did.clientbase.client.system.items.setting.Setting;
import yesnt.did.clientbase.client.system.items.setting.settings.*;
import yesnt.did.clientbase.core.util.Util;

import java.io.*;
import java.nio.file.Files;

//import yesnt.did.clientbase.client.gui.guis.hudeditor.element.HudElementElement;
//import yesnt.did.clientbase.client.gui.guis.hudeditor.element.HudCategoryElement;

public class FileUtils extends Util {
    public static FileUtils INSTANCE = new FileUtils();

    //? Reader and Writer
    private FileWriter fileWriter;
    private FileReader fileReader;

    //? Main file
    private final File clientDir = new File("FabricBaseClient");
    //? Config files
    private final File config = new File(clientDir, "config");
    private final File moduleConfigs = new File(config, "modules");
    private final File defaultConfig = new File(moduleConfigs, "default.json");

    JsonObject save = new JsonObject();

    public void configure() {
        createFiles();
    }

    public void createFiles() {
        try {
            boolean hadFiles = false;

            if (!clientDir.exists()) {
                Files.createDirectories(clientDir.toPath());
                Files.createDirectories(config.toPath());
                Files.createDirectories(moduleConfigs.toPath());
                Files.createFile(defaultConfig.toPath());
            }
            if (!config.exists()) {
                Files.createDirectories(config.toPath());
                Files.createDirectories(moduleConfigs.toPath());
                Files.createFile(defaultConfig.toPath());
            }
            if (!moduleConfigs.exists()) {
                Files.createDirectories(moduleConfigs.toPath());
                Files.createFile(defaultConfig.toPath());
            }
            if (!defaultConfig.exists()) {
                Files.createFile(defaultConfig.toPath());
            }
            if (clientDir.exists() && config.exists() && moduleConfigs.exists() && defaultConfig.exists()) {
                hadFiles = true;
            }

            if (hadFiles) {
                System.out.println("Files had.");
                loadConfig();
            } else {
                System.out.println("No files had.");
                saveConfig();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveConfig() {
        try {
            fileWriter = new FileWriter(defaultConfig);

            saveCategories(save);

            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(save, fileWriter);

            fileWriter.close();
            System.out.println("Config saved.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void saveCategories(JsonObject saves) {
        JsonObject categories = new JsonObject();
        saveModuleCategory(categories);
        JsonObject hudCategories = new JsonObject();
        saveHudCategory(hudCategories);

        saves.add("GUI", categories);
        saves.add("HUD", hudCategories);
    }
    public void saveModuleCategory(JsonObject categories) {
        for (ModuleCategoryElement moduleCategoryElement : BaseGUI.INSTANCE.moduleCategoryElements) {
            JsonObject categoryConfig = new JsonObject();

            String name = moduleCategoryElement.moduleCategory.getName();
            int layer = moduleCategoryElement.poseZ;
            int x = moduleCategoryElement.x;
            int y = moduleCategoryElement.y;
            boolean extended = moduleCategoryElement.extended;

            categoryConfig.addProperty("layer", layer);
            categoryConfig.addProperty("x", x);
            categoryConfig.addProperty("y", y);
            categoryConfig.addProperty("extended", extended);

            JsonObject modules = new JsonObject();
            saveModule(moduleCategoryElement, modules);
            categoryConfig.add("modules", modules);

            categories.add(name, categoryConfig);
        }
    }
    public void saveHudCategory(JsonObject categories) {
        /*for (CategoryElement categoryElement : BaseGUI.INSTANCE.categoryElements) {
            JsonObject categoryConfig = new JsonObject();

            String name = categoryElement.hudCategory.getName();
            int layer = categoryElement.poseZ;
            int x = categoryElement.x;
            int y = categoryElement.y;
            boolean extended = categoryElement.extended;

            categoryConfig.addProperty("layer", layer);
            categoryConfig.addProperty("x", x);
            categoryConfig.addProperty("y", y);
            categoryConfig.addProperty("extended", extended);

            JsonObject modules = new JsonObject();
            saveModule(categoryElement, modules);
            categoryConfig.add("elements", modules);

            categories.add(name, categoryConfig);
        }*/
    }
    /*public void saveHudCategory(JsonObject categories) {
        for (HudCategoryElement categoryFrame : HudScreen.INSTANCE.hudCategoryElements) {
            JsonObject categoryConfig = new JsonObject();

            String name = categoryFrame.category.getName();
            int layer = categoryFrame.poseZ;
            int x = categoryFrame.x;
            int y = categoryFrame.y;
            boolean extended = categoryFrame.extended;

            categoryConfig.addProperty("layer", layer);
            categoryConfig.addProperty("x", x);
            categoryConfig.addProperty("y", y);
            categoryConfig.addProperty("extended", extended);

            JsonObject elements = new JsonObject();
            saveElements(categoryFrame, elements);
            categoryConfig.add("elements", elements);
            categories.add(name, categoryConfig);
        }
    }*/

    /*public void saveElements(HudCategoryElement category, JsonObject elements) {
        for (HudElementElement hudElementElement : category.hudElementElements) {
            JsonObject moduleConfig = new JsonObject();

           /* String moduleName = hudElementElement.hudElement.getName();
            String moduleDisplayname = hudElementElement.hudElement.getDisplayname();
            boolean toggle = hudElementElement.hudElement.enabled();

            moduleConfig.addProperty("displayName", moduleDisplayname);
            saveHudElements(hudElementElement.hudElement, moduleConfig);
            moduleConfig.addProperty("enabled", toggle);

            JsonObject settings = new JsonObject();
            saveElementSetting(hudElementElement.hudElement, settings);
            moduleConfig.add("settings", settings);

            //elements.add(moduleName, moduleConfig);
        }
    }*/
    public void saveHudElements(yesnt.did.clientbase.client.system.items.hudelement.HudElement element, JsonObject elementJson) {
        JsonObject elementDimensions = new JsonObject();

        String name = "dimensions";
        int x = element.x;
        int y = element.y;
        int width = element.width;
        int height = element.height;

        elementDimensions.addProperty("x", x);
        elementDimensions.addProperty("y", y);
        elementDimensions.addProperty("width", width);
        elementDimensions.addProperty("height", height);

        elementJson.add(name, elementDimensions);
    }
    public void saveElementSetting(yesnt.did.clientbase.client.system.items.hudelement.HudElement element, JsonObject settings) {
        for (Setting<?> setting : element.getSettings()) {
            JsonObject settingConfig = new JsonObject();

            String settingName = setting.getName();
            settingSaveType(setting, settingConfig);

            settings.add(settingName, settingConfig);
        }
    }

    public void saveModule(ModuleCategoryElement category, JsonObject modules) {
        for (ModuleElement module : category.moduleElements) {
            JsonObject moduleConfig = new JsonObject();

            String moduleName = module.module.getName();
            String moduleDisplayname = module.module.getDisplayName();

            boolean moduleToggle = false;

            if (module.module instanceof ToggleableModule mod) {
                moduleToggle = mod.enabled();

            }

            moduleConfig.addProperty("displayName", moduleDisplayname);

            if (module.module instanceof ToggleableModule mod) {
                if (mod instanceof BaseClient) moduleConfig.addProperty("enabled", false);
                else moduleConfig.addProperty("enabled", moduleToggle);
            }


            JsonObject settings = new JsonObject();
            saveSetting(module.module, settings);
            moduleConfig.add("settings", settings);

            modules.add(moduleName, moduleConfig);
        }
    }
    public void saveSetting(Module module, JsonObject settings) {
        for (Setting<?> setting : module.getSettings()) {
            JsonObject settingConfig = new JsonObject();

            String settingName = setting.getName();
            settingSaveType(setting, settingConfig);

            settings.add(settingName, settingConfig);
        }
    }
    public void settingSaveType(Setting<?> setting, JsonObject settingConfig) {
        String settingDisplayName = setting.getDisplayName();
        settingConfig.addProperty("displayName", settingDisplayName);

        switch (setting) {
            case BindSetting bindSetting -> {
                int keybind = bindSetting.getValue();
                settingConfig.addProperty("key", keybind);
            }
            case BooleanSetting booleanSetting -> {
                boolean toggle = booleanSetting.getValue();
                settingConfig.addProperty("enabled", toggle);
            }
            case ColorSetting colorSetting -> {
                int red = colorSetting.getRed();
                int green = colorSetting.getGreen();
                int blue = colorSetting.getBlue();
                int alpha = colorSetting.getAlpha();
                int numValue = colorSetting.getNumberValue();
                settingConfig.addProperty("redValue", red);
                settingConfig.addProperty("greenValue", green);
                settingConfig.addProperty("blueValue", blue);
                settingConfig.addProperty("alphaValue", alpha);
                settingConfig.addProperty("numberValue", numValue);
            }
            case EnumSetting<?> enumSetting -> {
                String value = enumSetting.getDisplayValue();
                settingConfig.addProperty("value", value);
            }
            case NumberSetting<?> numberSetting -> {
                Number value = numberSetting.getValue();
                settingConfig.addProperty("value", value);
            }
            case StringSetting stringSetting -> {
                String value = stringSetting.getValue();
                settingConfig.addProperty("value", value);
            }
            default -> {
            }
        }
    }

    public void loadConfig() {
        try {
            fileReader = new FileReader(defaultConfig);
            System.out.println("Read file.");
            try {
                JsonObject jsonObject = JsonParser.parseReader(fileReader).getAsJsonObject();

                loadCategories(jsonObject);
                System.out.println("Config loaded.");
            } catch (IllegalStateException | NullPointerException e) {
                System.out.println("nel");
                saveCategories(save);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public void loadCategories(JsonObject loads) {
        JsonObject categories = loads.getAsJsonObject("GUI");
        loadCategory(categories);
        JsonObject hudCategories = loads.getAsJsonObject("HUD");
        //loadHudCategory(hudCategories);
    }

    public void loadCategory(JsonObject categories) {
        for (ModuleCategoryElement moduleCategoryElement : BaseGUI.INSTANCE.moduleCategoryElements) {
            JsonObject categoryName = categories.getAsJsonObject(moduleCategoryElement.moduleCategory.getName());
            moduleCategoryElement.poseZ = categoryName.get("layer").getAsInt();
            moduleCategoryElement.x = categoryName.get("x").getAsInt();
            moduleCategoryElement.y = categoryName.get("y").getAsInt();
            moduleCategoryElement.extended = categoryName.get("extended").getAsBoolean();

            JsonObject modules = categoryName.getAsJsonObject("modules");
            loadModule(moduleCategoryElement, modules);
        }
    }
    /*public void loadHudCategory(JsonObject categories) {
        for (HudCategoryElement hudCategoryElement : HudScreen.INSTANCE.hudCategoryElements) {
            JsonObject categoryName = categories.getAsJsonObject(hudCategoryElement.category.getName());

            hudCategoryElement.poseZ = categoryName.get("layer").getAsInt();
            hudCategoryElement.x = categoryName.get("x").getAsInt();
            hudCategoryElement.y = categoryName.get("y").getAsInt();
            hudCategoryElement.extended = categoryName.get("extended").getAsBoolean();

            JsonObject elements = categoryName.getAsJsonObject("elements");
            loadElement(hudCategoryElement, elements);
        }
    }*/
    /*public void loadElement(HudCategoryElement categoryFrame, JsonObject elements) {
        for (HudElementElement hudElementElement : categoryFrame.hudElementElements) {
            /*JsonObject elementName = elements.getAsJsonObject(hudElementElement.hudElement.getName());

            hudElementElement.hudElement.setDisplayname(elementName.get("displayName").getAsString());
            specificElement(hudElementElement.hudElement, elementName);
            hudElementElement.hudElement.setEnabled(elementName.get("enabled").getAsBoolean());

            JsonObject settings = elementName.getAsJsonObject("settings");
            loadSetting(hudElementElement.hudElement, settings);
        }
    }*/
    public void specificElement(yesnt.did.clientbase.client.system.items.hudelement.HudElement hudElement, JsonObject elementName) {
        JsonObject elementBounds = elementName.getAsJsonObject("dimensions");

        hudElement.x = elementBounds.get("x").getAsInt();
        hudElement.y = elementBounds.get("y").getAsInt();
        hudElement.width = elementBounds.get("width").getAsInt();
        hudElement.height = elementBounds.get("height").getAsInt();
    }
    public void loadModule(ModuleCategoryElement categoryFrame, JsonObject modules) {
        for (ModuleElement moduleFrame : categoryFrame.moduleElements) {
            JsonObject moduleName = modules.getAsJsonObject(moduleFrame.module.getName());

            moduleFrame.module.setDisplayname(moduleName.get("displayName").getAsString());

            if (moduleFrame.module instanceof ToggleableModule toggleableModule) {
                toggleableModule.setEnabled(moduleName.get("enabled").getAsBoolean());
            }

            JsonObject settings = moduleName.getAsJsonObject("settings");
            loadSetting(moduleFrame.module, settings);
        }
    }
    public void loadSetting(Module module, JsonObject settings) {
        for (Setting<?> setting : module.getSettings()) {
            JsonObject settingName = settings.getAsJsonObject(setting.getName());

            setting.setName(settingName.get("displayName").getAsString());
            settingLoadType(setting, settingName);
        }
    }
    public void loadSetting(yesnt.did.clientbase.client.system.items.hudelement.HudElement hudElement, JsonObject settings) {
        for (Setting<?> setting : hudElement.getSettings()) {
            JsonObject settingName = settings.getAsJsonObject(setting.getName());

            setting.setName(settingName.get("displayName").getAsString());
            settingLoadType(setting, settingName);
        }
    }
    public void settingLoadType(Setting<?> setting, JsonObject settingName) {
        switch (setting) {
            case BindSetting bindSetting -> {
                bindSetting.setValue(settingName.get("key").getAsInt());
            }
            case BooleanSetting booleanSetting -> {
                booleanSetting.setValue(settingName.get("enabled").getAsBoolean());
            }
            case ColorSetting colorSetting -> {
                colorSetting.setRed(settingName.get("redValue").getAsInt());
                colorSetting.setGreen(settingName.get("greenValue").getAsInt());
                colorSetting.setBlue(settingName.get("blueValue").getAsInt());
                colorSetting.setAlpha(settingName.get("alphaValue").getAsInt());
                colorSetting.setNumberValue(settingName.get("numberValue").getAsInt());
            }
            case EnumSetting<?> enumSetting -> {
                enumSetting.setValue(settingName.get("value").getAsString());
            }
            case NumberSetting<?> numberSetting -> {
                numberSetting.setValue(settingName.get("value").getAsDouble());
            }
            case StringSetting stringSetting -> {
                stringSetting.setValue(settingName.get("value").getAsString());
            }
            default -> {
            }
        }
    }
}
